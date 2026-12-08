package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_KetNoiSQL extends JFrame {

    private JTextField txt_server;
    private JTextField txt_port;
    private JTextField txt_database;
    private JTextField txt_user;
    private JPasswordField txt_password;
    private JButton btn_test;
    private JButton btn_history;
    private JLabel lbl_status;

    public frm_KetNoiSQL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Kết nối Microsoft SQL Server");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("KẾT NỐI MICROSOFT SQL SERVER");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panel.add(title, g);

        g.gridwidth = 1;
        txt_server = new JTextField("127.0.0.1", 26);
        txt_port = new JTextField("14333", 10);
        txt_database = new JTextField("LAB5_HamBam", 26);
        txt_user = new JTextField("lab5_user", 26);
        txt_password = new JPasswordField(26);

        Object[][] fields = {
            {"Server:", txt_server},
            {"Port:", txt_port},
            {"Database:", txt_database},
            {"User:", txt_user},
            {"Password:", txt_password}
        };
        for (int i = 0; i < fields.length; i++) {
            g.gridx = 0; g.gridy = i + 1; g.weightx = 0;
            panel.add(new JLabel((String) fields[i][0]), g);
            g.gridx = 1; g.weightx = 1;
            panel.add((Component) fields[i][1], g);
        }

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_test = new JButton("Test Connection");
        btn_history = new JButton("Xem lịch sử");
        btnPanel.add(btn_test);
        btnPanel.add(btn_history);
        g.gridx = 1; g.gridy = 6;
        panel.add(btnPanel, g);

        lbl_status = new JLabel("Chưa kết nối.");
        lbl_status.setPreferredSize(new Dimension(450, 40));
        g.gridx = 0; g.gridy = 7; g.gridwidth = 2;
        panel.add(lbl_status, g);

        btn_test.addActionListener(e -> btn_testActionPerformed());
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));

        setContentPane(panel);
        pack();
        setResizable(false);
    }

    private void btn_testActionPerformed() {
        try {
            int port = Integer.parseInt(txt_port.getText().trim());
            DbConfig.set(txt_server.getText().trim(), port, txt_database.getText().trim(),
                    txt_user.getText().trim(), txt_password.getPassword());
            lbl_status.setText("<html>" + DbConfig.test() + "</html>");
        } catch (Exception ex) {
            DbConfig.clear();
            lbl_status.setText("<html>Kết nối thất bại: " + ex.getMessage() + "</html>");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Không kết nối được SQL Server", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_KetNoiSQL().setVisible(true));
    }
}
