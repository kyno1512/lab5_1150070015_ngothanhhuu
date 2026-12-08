package week_05;

import java.awt.*;
import java.security.cert.X509Certificate;
import javax.swing.*;

public class frm_SSL extends JFrame {

    private X509Certificate certificate;
    private JTextField txt_cn, txt_o, txt_ou, txt_l, txt_st, txt_c;
    private JButton btn_generate, btn_save;
    private JTextArea txt_info, txt_certificate;
    private JLabel lbl_status;

    public frm_SSL() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("X.509 Certificate");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(5, 6, 5, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("CHỨNG CHỈ X.509 TỰ KÝ (RSA 2048 + SHA256withRSA)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 4;
        panel.add(title, g);

        txt_cn = new JTextField("lab5.local", 18);
        txt_o = new JTextField("Truong Dai hoc", 20);
        txt_ou = new JTextField("Khoa CNTT", 18);
        txt_l = new JTextField("Ho Chi Minh", 20);
        txt_st = new JTextField("Ho Chi Minh", 18);
        txt_c = new JTextField("VN", 6);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 1; panel.add(new JLabel("CN (tên miền):"), g);
        g.gridx = 1; g.weightx = 1; panel.add(txt_cn, g);
        g.gridx = 2; g.weightx = 0; panel.add(new JLabel("O (tổ chức):"), g);
        g.gridx = 3; g.weightx = 1; panel.add(txt_o, g);

        g.gridx = 0; g.gridy = 2; g.weightx = 0; panel.add(new JLabel("OU (đơn vị):"), g);
        g.gridx = 1; g.weightx = 1; panel.add(txt_ou, g);
        g.gridx = 2; g.weightx = 0; panel.add(new JLabel("L (thành phố):"), g);
        g.gridx = 3; g.weightx = 1; panel.add(txt_l, g);

        g.gridx = 0; g.gridy = 3; g.weightx = 0; panel.add(new JLabel("ST (tỉnh):"), g);
        g.gridx = 1; g.weightx = 1; panel.add(txt_st, g);
        g.gridx = 2; g.weightx = 0; panel.add(new JLabel("C (quốc gia):"), g);
        g.gridx = 3; g.weightx = 1; panel.add(txt_c, g);

        JPanel bp = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_generate = new JButton("Generate Certificate");
        btn_save = new JButton("Save Certificate");
        bp.add(btn_generate); bp.add(btn_save);
        g.gridx = 1; g.gridy = 4; g.gridwidth = 3;
        panel.add(bp, g);

        Font mono = new Font("Monospaced", Font.PLAIN, 11);
        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 5; g.weightx = 0; g.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("Thông tin:"), g);
        txt_info = new JTextArea(6, 56);
        txt_info.setLineWrap(true); txt_info.setEditable(false); txt_info.setFont(mono);
        g.gridx = 1; g.gridwidth = 3; g.weightx = 1;
        panel.add(new JScrollPane(txt_info), g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 6; g.weightx = 0;
        panel.add(new JLabel("PEM:"), g);
        txt_certificate = new JTextArea(8, 56);
        txt_certificate.setLineWrap(false); txt_certificate.setEditable(false); txt_certificate.setFont(mono);
        g.gridx = 1; g.gridwidth = 3; g.weightx = 1;
        panel.add(new JScrollPane(txt_certificate), g);

        lbl_status = new JLabel("Nhập thông tin rồi bấm Generate Certificate.");
        lbl_status.setPreferredSize(new Dimension(560, 36));
        g.gridx = 1; g.gridy = 7; g.gridwidth = 3;
        panel.add(lbl_status, g);

        btn_generate.addActionListener(e -> btn_generateActionPerformed());
        btn_save.addActionListener(e -> btn_saveActionPerformed());

        setContentPane(panel);
        pack();
    }

    private void btn_generateActionPerformed() {
        try {
            certificate = SSLUtil.generate(txt_cn.getText(), txt_o.getText(), txt_ou.getText(),
                    txt_l.getText(), txt_st.getText(), txt_c.getText());
            txt_info.setText(SSLUtil.describe(certificate));
            txt_info.setCaretPosition(0);
            txt_certificate.setText(SSLUtil.toPem(certificate));
            txt_certificate.setCaretPosition(0);
            lbl_status.setText("<html>Đã tạo chứng chỉ. " + HistoryDao.tryInsertCertificate(certificate) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Không tạo được chứng chỉ: " + ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed() {
        if (certificate == null) {
            JOptionPane.showMessageDialog(this, "Hãy Generate Certificate trước.");
            return;
        }
        String path = FileTextIO.saveString(this, txt_certificate.getText(), "lab5_certificate.pem.txt");
        if (path != null) {
            lbl_status.setText("<html>Đã lưu chứng chỉ PEM: " + path + "</html>");
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_SSL().setVisible(true));
    }
}
