# BÀI 6 – TEST CASE KIỂM THỬ FORM "USER EDITION" (KẾT NỐI SQL SERVER)

## 1. Mục tiêu
Thiết kế test case cho Form theo hình Bài 6: **User Edition** (Create/Update/Delete/Reset) có kết nối **SQL Server**.

Các trường trên Form:
- **Username** (bắt buộc, UNIQUE, 3–50 ký tự, không được toàn khoảng trắng)
- **Password** (bắt buộc, 1–100 ký tự)
- **Fullname** (không bắt buộc, tối đa 100 ký tự)
- **Email** (không bắt buộc, nếu có thì đúng định dạng cơ bản, UNIQUE)

## 2. Kịch bản kiểm thử

| ID kịch bản | Mô tả |
|-------------|--------|
| KB01 | Kết nối SQL Server và tải dữ liệu |
| KB02 | Create user |
| KB03 | Update user |
| KB04 | Delete user |
| KB05 | Reset form (xóa input/khôi phục trạng thái) |
| KB06 | Lỗi kết nối SQL Server |
| KB07 | Validate nhập liệu (NOT NULL, UNIQUE, độ dài, email format) |

---

## 3. Bảng test case

| TC_ID | Kịch bản | Mô tả test case | Đầu vào | Kết quả mong đợi | Ưu tiên |
|-------|----------|-----------------|---------|------------------|---------|
| TC01 | KB01 | Mở form khi SQL Server chạy, kết nối đúng | Connection OK | Load form + load user list thành công | Cao |
| TC02 | KB06 | Mở form khi SQL Server tắt / sai server | Connection FAIL | Thông báo lỗi kết nối, không crash | Cao |
| TC03 | KB02 | Create user hợp lệ | username=user03, pass=123, fullname=..., email=user03@gmail.com | Lưu thành công, SELECT thấy bản ghi | Cao |
| TC04 | KB07 | Username rỗng | username="" | Báo lỗi, không lưu | Cao |
| TC05 | KB07 | Username < 3 ký tự | username="ab" | Báo lỗi, không lưu | Trung bình |
| TC06 | KB07 | Username trùng (UNIQUE) | username="admin" (đã tồn tại) | Báo lỗi trùng, không lưu | Cao |
| TC07 | KB07 | Password rỗng | password="" | Báo lỗi, không lưu | Cao |
| TC08 | KB07 | Fullname quá dài >100 | fullname=101 ký tự | Báo lỗi, không lưu | Trung bình |
| TC09 | KB07 | Email sai định dạng | email="abc" | Báo lỗi, không lưu | Trung bình |
| TC10 | KB07 | Email trùng (UNIQUE) | email="admin@gmail.com" (đã tồn tại) | Báo lỗi trùng, không lưu | Cao |
| TC11 | KB03 | Update hợp lệ | Sửa fullname/email hợp lệ | Cập nhật thành công, SELECT thấy dữ liệu mới | Trung bình |
| TC12 | KB04 | Delete user | Chọn user, bấm Delete | Xóa thành công, SELECT không còn | Trung bình |
| TC13 | KB05 | Reset form | Bấm Reset | Các field về rỗng/giá trị mặc định, không ghi DB | Thấp |

---

## 4. Điều kiện tiền đề
- Đã chạy file `Bai6/SQL_Bai6.sql` trong SSMS để tạo bảng `dbo.AppUser`.
- Có SQL Server instance và database (ví dụ: `Lab6`).

## 5. Cách thực thi và tái lập
- Với mỗi TC: ghi rõ bước thao tác trên Form, dữ liệu nhập, và kiểm tra bằng câu lệnh:
  - `SELECT * FROM dbo.AppUser ORDER BY UserId DESC;`
- Nếu phát hiện lỗi: ghi vào `BugReport_Bai6.md` kèm **TC_ID**, dữ liệu đầu vào, và kết quả SELECT.
