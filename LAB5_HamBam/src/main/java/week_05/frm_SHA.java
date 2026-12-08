package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_SHA extends JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_sha;
    private JTextArea txt_sha1;
    private JTextArea txt_sha256;
    private JTextArea txt_sha512;
    private JLabel lbl_status;

    public frm_SHA() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("SHA Hash");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("HỌ HÀM BĂM SHA (SHA-1, SHA-256, SHA-512)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panel.add(title, g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 1; g.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("Plaintext:"), g);

        txt_plaintext = new JTextArea(3, 50);
        txt_plaintext.setLineWrap(true);
        g.gridx = 1; g.weightx = 1;
        panel.add(new JScrollPane(txt_plaintext), g);

        btn_sha = new JButton("SHA Hash");
        JPanel bp = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        bp.add(btn_sha);
        g.gridx = 1; g.gridy = 2;
        panel.add(bp, g);

        Font mono = new Font("Monospaced", Font.PLAIN, 12);
        txt_sha1 = new JTextArea(2, 50);
        txt_sha1.setLineWrap(true); txt_sha1.setEditable(false); txt_sha1.setFont(mono);
        txt_sha256 = new JTextArea(2, 50);
        txt_sha256.setLineWrap(true); txt_sha256.setEditable(false); txt_sha256.setFont(mono);
        txt_sha512 = new JTextArea(3, 50);
        txt_sha512.setLineWrap(true); txt_sha512.setEditable(false); txt_sha512.setFont(mono);

        Object[][] outs = {{"SHA-1:", txt_sha1}, {"SHA-256:", txt_sha256}, {"SHA-512:", txt_sha512}};
        for (int i = 0; i < outs.length; i++) {
            g.gridx = 0; g.gridy = 3 + i; g.weightx = 0;
            panel.add(new JLabel((String) outs[i][0]), g);
            g.gridx = 1; g.weightx = 1;
            panel.add(new JScrollPane((Component) outs[i][1]), g);
        }

        lbl_status = new JLabel("Nhập văn bản rồi bấm SHA Hash.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        g.gridx = 1; g.gridy = 6;
        panel.add(lbl_status, g);

        btn_sha.addActionListener(e -> btn_shaActionPerformed());

        setContentPane(panel);
        pack();
    }

    private void btn_shaActionPerformed() {
        String text = txt_plaintext.getText();
        try {
            txt_sha1.setText(SHAUtil.sha1(text));
            txt_sha256.setText(SHAUtil.sha256(text));
            txt_sha512.setText(SHAUtil.sha512(text));
            HistoryDao.tryInsertDigest("SHA-1", "TEXT", null, txt_sha1.getText());
            HistoryDao.tryInsertDigest("SHA-512", "TEXT", null, txt_sha512.getText());
            lbl_status.setText("<html>Độ dài: 40 / 64 / 128 ký tự HEX. "
                    + HistoryDao.tryInsertDigest("SHA-256", "TEXT", null, txt_sha256.getText()) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_SHA().setVisible(true));
    }
}
