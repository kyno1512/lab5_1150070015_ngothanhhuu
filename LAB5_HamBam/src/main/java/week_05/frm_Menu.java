package week_05;

import java.awt.*;
import javax.swing.*;

public class frm_Menu extends JFrame {

    private JButton btn_md5, btn_sha, btn_file, btn_ssl, btn_bcrypt, btn_sql, btn_history;

    public frm_Menu() {
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("LAB 5 - Hàm băm");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        JPanel header = new JPanel(new GridLayout(2, 1, 4, 4));
        JLabel title = new JLabel("LAB 5 - HÀM BĂM, CHỨNG CHỈ SỐ, BCRYPT", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        JLabel sub = new JLabel("Chọn bài để mở form tương ứng:", SwingConstants.CENTER);
        header.add(title);
        header.add(sub);
        root.add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 12, 12));
        btn_md5 = makeBtn("5.1 MD5");
        btn_sha = makeBtn("5.2 SHA");
        btn_file = makeBtn("5.3 File Hash");
        btn_ssl = makeBtn("5.4 Chứng chỉ X.509");
        btn_bcrypt = makeBtn("5.5 BCrypt");
        btn_sql = makeBtn("Kết nối SQL Server");
        btn_history = makeBtn("Xem lịch sử băm");

        grid.add(btn_md5);
        grid.add(btn_sha);
        grid.add(btn_file);
        grid.add(btn_ssl);
        grid.add(btn_bcrypt);
        grid.add(btn_sql);
        grid.add(btn_history);
        grid.add(new JLabel());
        grid.add(new JLabel());
        root.add(grid, BorderLayout.CENTER);

        JLabel footer = new JLabel("Ngô Thành Hữu - MSSV: 1150070015 - Lớp: 11-TMĐT", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        root.add(footer, BorderLayout.SOUTH);

        btn_md5.addActionListener(e -> new frm_MD5().setVisible(true));
        btn_sha.addActionListener(e -> new frm_SHA().setVisible(true));
        btn_file.addActionListener(e -> new frm_FileHash().setVisible(true));
        btn_ssl.addActionListener(e -> new frm_SSL().setVisible(true));
        btn_bcrypt.addActionListener(e -> new frm_BCrypt().setVisible(true));
        btn_sql.addActionListener(e -> new frm_KetNoiSQL().setVisible(true));
        btn_history.addActionListener(e -> new frm_LichSu().setVisible(true));

        setContentPane(root);
        pack();
        setResizable(false);
    }

    private JButton makeBtn(String text) {
        JButton b = new JButton(text);
        b.setPreferredSize(new Dimension(200, 38));
        b.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return b;
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> new frm_Menu().setVisible(true));
    }
}
