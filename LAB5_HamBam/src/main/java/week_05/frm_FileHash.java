package week_05;

import java.awt.*;
import java.nio.file.Path;
import javax.swing.*;

public class frm_FileHash extends JFrame {

    private JTextField txt_path;
    private JButton btn_choose;
    private JButton btn_hash;
    private JButton btn_save;
    private JButton btn_verify;
    private JTextField txt_hash;
    private JLabel lbl_result;
    private JLabel lbl_status;

    public frm_FileHash() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("File Hash - SHA-256");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("KIỂM TRA TÍNH TOÀN VẸN TỆP (SHA-256)");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 3;
        panel.add(title, g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 1;
        panel.add(new JLabel("Tệp:"), g);

        txt_path = new JTextField(38);
        g.gridx = 1; g.weightx = 1;
        panel.add(txt_path, g);

        btn_choose = new JButton("Choose File");
        g.gridx = 2; g.weightx = 0;
        panel.add(btn_choose, g);

        JPanel bp = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btn_hash = new JButton("File Hash");
        btn_save = new JButton("Save Hash");
        btn_verify = new JButton("Verify Hash");
        bp.add(btn_hash); bp.add(btn_save); bp.add(btn_verify);
        g.gridx = 1; g.gridy = 2; g.gridwidth = 2;
        panel.add(bp, g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 3;
        panel.add(new JLabel("SHA-256:"), g);

        txt_hash = new JTextField(50);
        txt_hash.setEditable(false);
        txt_hash.setFont(new Font("Monospaced", Font.PLAIN, 12));
        g.gridx = 1; g.gridwidth = 2; g.weightx = 1;
        panel.add(txt_hash, g);

        g.gridwidth = 1;
        g.gridx = 0; g.gridy = 4; g.weightx = 0;
        panel.add(new JLabel("Kết quả:"), g);

        lbl_result = new JLabel(" ");
        lbl_result.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lbl_result.setPreferredSize(new Dimension(300, 36));
        g.gridx = 1; g.gridwidth = 2;
        panel.add(lbl_result, g);

        lbl_status = new JLabel("Bấm Choose File để chọn tệp.");
        lbl_status.setPreferredSize(new Dimension(520, 36));
        g.gridx = 1; g.gridy = 5; g.gridwidth = 2;
        panel.add(lbl_status, g);

        btn_choose.addActionListener(e -> btn_chooseActionPerformed());
        btn_hash.addActionListener(e -> btn_hashActionPerformed());
        btn_save.addActionListener(e -> btn_saveActionPerformed());
        btn_verify.addActionListener(e -> btn_verifyActionPerformed());

        setContentPane(panel);
        pack();
    }

    private Path selectedFile() {
        if (txt_path.getText().isBlank()) {
            throw new IllegalStateException("Hãy bấm Choose File để chọn tệp.");
        }
        return Path.of(txt_path.getText().trim());
    }

    private void btn_chooseActionPerformed() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            txt_path.setText(chooser.getSelectedFile().getAbsolutePath());
            txt_hash.setText("");
            lbl_result.setText(" ");
        }
    }

    private void btn_hashActionPerformed() {
        try {
            Path file = selectedFile();
            String hash = FileHashUtil.sha256(file);
            txt_hash.setText(hash);
            lbl_status.setText("<html>Đã băm tệp " + file.getFileName() + ". "
                    + HistoryDao.tryInsertDigest("SHA-256", "FILE", file.getFileName().toString(), hash) + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_saveActionPerformed() {
        try {
            Path side = FileHashUtil.saveHash(selectedFile());
            lbl_status.setText("<html>Đã lưu " + side + "</html>");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btn_verifyActionPerformed() {
        try {
            boolean ok = FileHashUtil.verify(selectedFile());
            lbl_result.setText(ok ? "MATCH" : "MISMATCH");
            lbl_result.setForeground(ok ? new Color(0, 128, 0) : Color.RED);
            lbl_status.setText(ok ? "Tệp KHÔNG bị thay đổi so với lúc Save Hash."
                    : "Tệp ĐÃ BỊ THAY ĐỔI so với lúc Save Hash!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_FileHash().setVisible(true));
    }
}
