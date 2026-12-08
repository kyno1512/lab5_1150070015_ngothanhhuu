package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_BCrypt extends JFrame {

    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_hash, btn_verify, btn_register, btn_login;
    private JTextArea txt_hash;
    private JLabel lbl_result, lbl_status;

    public frm_BCrypt() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("BCrypt Password");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("BĂM MẬT KHẨU BẰNG BCRYPT");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 3;
        panel.add(title, g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 1; panel.add(new JLabel("Username:"), g);
        txt_user = new JTextField("sinhvien01", 22);
        g.gridx = 1; g.weightx = 1; panel.add(txt_user, g);

        g.gridx = 0; g.gridy = 2; g.weightx = 0; panel.add(new JLabel("Password:"), g);
        txt_password = new JPasswordField(22);
        g.gridx = 1; g.weightx = 1; panel.add(txt_password, g);
        g.gridx = 2; g.weightx = 0; panel.add(new JLabel("(ít nhất 8 ký tự)"), g);

        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_hash = new JButton("Hash Password");
        btn_verify = new JButton("Verify Password");
        p1.add(btn_hash); p1.add(btn_verify);
        g.gridx = 1; g.gridy = 3; g.gridwidth = 2;
        panel.add(p1, g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 4; g.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("BCrypt hash:"), g);
        txt_hash = new JTextArea(2, 48);
        txt_hash.setLineWrap(true);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        g.gridx = 1; g.gridwidth = 2; g.weightx = 1;
        panel.add(new JScrollPane(txt_hash), g);

        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_register = new JButton("Register SQL");
        btn_login = new JButton("Login SQL");
        p2.add(btn_register); p2.add(btn_login);
        g.gridx = 1; g.gridy = 5; g.gridwidth = 2;
        panel.add(p2, g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 6; g.weightx = 0;
        panel.add(new JLabel("Kết quả:"), g);
        lbl_result = new JLabel(" ");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lbl_result.setPreferredSize(new Dimension(380, 36));
        g.gridx = 1; g.gridwidth = 2;
        panel.add(lbl_result, g);

        lbl_status = new JLabel("Nhập mật khẩu rồi bấm Hash Password.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        g.gridx = 1; g.gridy = 7; g.gridwidth = 2;
        panel.add(lbl_status, g);

        btn_hash.addActionListener(e -> btn_hashActionPerformed());
        btn_verify.addActionListener(e -> btn_verifyActionPerformed());
        btn_register.addActionListener(e -> btn_registerActionPerformed());
        btn_login.addActionListener(e -> btn_loginActionPerformed());

        setContentPane(panel);
        pack();
    }

    private void btn_hashActionPerformed() {
        String password = new String(txt_password.getPassword());
        try {
            long start = System.currentTimeMillis();
            String hash = BCryptUtil.hash(password);
            txt_hash.setText(hash);
            lbl_result.setText(" ");
            lbl_status.setText("Băm mất " + (System.currentTimeMillis() - start) + " ms. Bấm lại: chuỗi khác (salt mới).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Mật khẩu không hợp lệ", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed() {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = BCryptUtil.verify(password, txt_hash.getText().trim());
            lbl_result.setText(ok ? "ĐÚNG mật khẩu" : "SAI mật khẩu");
            lbl_result.setForeground(ok ? new Color(0, 128, 0) : Color.RED);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_registerActionPerformed() {
        String password = new String(txt_password.getPassword());
        try {
            UserDao.register(txt_user.getText(), password);
            lbl_result.setText(" ");
            lbl_status.setText("Đăng ký thành công (SQL Server chỉ lưu chuỗi BCrypt).");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_loginActionPerformed() {
        String password = new String(txt_password.getPassword());
        try {
            boolean ok = UserDao.login(txt_user.getText(), password);
            lbl_result.setText(ok ? "ĐĂNG NHẬP THÀNH CÔNG" : "SAI USERNAME/MẬT KHẨU");
            lbl_result.setForeground(ok ? new Color(0, 128, 0) : Color.RED);
        } catch (java.sql.SQLException ex) {
            JOptionPane.showMessageDialog(this, "Lỗi SQL Server: " + ex.getMessage(),
                    "Lỗi SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_BCrypt().setVisible(true));
    }
}
