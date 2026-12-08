package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_MD5 extends JFrame {

    private JTextArea txt_plaintext;
    private JButton btn_md5;
    private JTextField txt_hash;
    private JLabel lbl_status;

    public frm_MD5() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("MD5 Hash");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("HÀM BĂM MD5");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panel.add(title, g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 1; g.anchor = GridBagConstraints.NORTHWEST;
        panel.add(new JLabel("Plaintext:"), g);

        txt_plaintext = new JTextArea(4, 46);
        txt_plaintext.setLineWrap(true);
        txt_plaintext.setWrapStyleWord(true);
        g.gridx = 1; g.weightx = 1;
        panel.add(new JScrollPane(txt_plaintext), g);

        JPanel act = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btn_md5 = new JButton("MD5 Hash");
        act.add(btn_md5);
        act.add(new JLabel("(kết quả: 128 bit = 32 ký tự HEX)"));
        g.gridx = 1; g.gridy = 2;
        panel.add(act, g);

        g.gridx = 0; g.gridy = 3; g.weightx = 0;
        panel.add(new JLabel("MD5:"), g);

        txt_hash = new JTextField(46);
        txt_hash.setEditable(false);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        g.gridx = 1; g.weightx = 1;
        panel.add(txt_hash, g);

        lbl_status = new JLabel("Nhập văn bản rồi bấm MD5 Hash.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        g.gridx = 1; g.gridy = 4;
        panel.add(lbl_status, g);

        btn_md5.addActionListener(e -> btn_md5ActionPerformed());

        setContentPane(panel);
        pack();
    }

    private void btn_md5ActionPerformed() {
        String text = txt_plaintext.getText();
        try {
            String hash = MD5Util.md5(text);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Độ dài " + hash.length() + " ký tự HEX. "
                    + HistoryDao.tryInsertDigest("MD5", "TEXT", null, hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_MD5().setVisible(true));
    }
}
