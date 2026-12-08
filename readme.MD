\# LAB 5 – HÀM BĂM, CHỨNG CHỈ SỐ X.509 VÀ BCRYPT



Học phần \*\*An toàn và Bảo mật Thông tin\*\* – Triển khai bằng \*\*Java (Maven, Swing, JDK 17+, Apache NetBeans 24)\*\* kết hợp \*\*Microsoft SQL Server\*\*.



\## Thông tin sinh viên

\- \*\*Họ và tên sinh viên:\*\* Ngô Thành Hữu

\- \*\*Mã số sinh viên (MSSV):\*\* 1150070015

\- \*\*Lớp:\*\* 11-TMĐT

\- \*\*Link Video Demo YouTube:\*\* https://youtu.be/mpV_LuiMJ8E



\## Cấu trúc thư mục

\- `03\_SQL\_SERVER/`: Script khởi tạo cơ sở dữ liệu `LAB5\_HamBam` và 3 bảng `dbo.HashHistory`, `dbo.PasswordUsers`, `dbo.CertificateHistory` (`01\_TAO\_CSDL.sql`), tạo tài khoản `lab5\_user` (`02\_TAO\_TAI\_KHOAN.sql`) và truy vấn kiểm tra dữ liệu (`03\_KIEM\_TRA.sql`).

\- `LAB5\_HamBam/`: Project Maven (package `week\_05`) gồm:

&#x20; - Lớp xử lý lõi \& DAO: `HashUtil`, `FileTextIO`, `DbConfig`, `HistoryDao`, `MD5Util`, `SHAUtil`, `FileHashUtil`, `SSLUtil` (RSA 2048 + SHA256withRSA), `BCryptUtil` (jBCrypt cost 12), `UserDao`

&#x20; - Bài 5.1 – 5.3: `frm\_MD5` (Hàm băm MD5), `frm\_SHA` (Họ hàm băm SHA-1/256/512), `frm\_FileHash` (Kiểm tra toàn vẹn tệp bằng SHA-256, tạo và xác minh tệp `.sha256`)

&#x20; - Bài 5.4 – 5.5: `frm\_SSL` (Tạo, hiển thị và xuất chứng chỉ số tự ký X.509 định dạng PEM), `frm\_BCrypt` (Băm/xác minh mật khẩu BCrypt và đăng ký/đăng nhập SQL Server)

&#x20; - Tích hợp hệ thống: `frm\_Menu`, `frm\_KetNoiSQL`, `frm\_LichSu`

\- `hopdong.txt`: Tệp văn bản mẫu dùng kiểm thử toàn vẹn SHA-256 (Bài 5.3).

\- `so\_do\_lab5.drawio`, `so\_do\_lab5\_luong\_xu\_ly.drawio`: Sơ đồ kiến trúc và luồng xử lý Lab 5 vẽ bằng Draw.io.

\- `LAB5\_1150070015\_NgoThanhHuu.docx`: Báo cáo thực hành kèm ảnh minh chứng kiểm thử.



\## Hướng dẫn chạy nhanh

1\. Trong \*\*SSMS\*\*, chạy `03\_SQL\_SERVER/01\_TAO\_CSDL.sql` và `03\_SQL\_SERVER/02\_TAO\_TAI\_KHOAN.sql` (SQL Server bật TCP/IP cổng `14333` và Mixed Mode).

2\. Mở thư mục `LAB5\_HamBam` bằng \*\*Apache NetBeans 24\*\* → \*\*Clean and Build (Shift+F11)\*\*.

3\. Chạy chương trình chính: bấm \*\*Run Project (F6)\*\* (`week\_05.frm\_Menu`) → vào \*\*Kết nối SQL Server\*\* (`lab5\_user` / `LabUser@2026`) → bấm \*\*Test Connection\*\* trước khi chạy các bài 5.1 – 5.5 để lưu lịch sử vào `LAB5\_HamBam`.

4\. Kiểm tra dữ liệu đã lưu trên giao diện \*\*Xem lịch sử băm\*\* hoặc chạy `03\_SQL\_SERVER/03\_KIEM\_TRA.sql` trong SSMS.

