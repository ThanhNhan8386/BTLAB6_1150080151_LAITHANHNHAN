# BÀI 4 – TEST CASE KIỂM THỬ FORM "ADD ORGANIZATION UNIT" (KẾT NỐI SQL SERVER)

## 1. Mục tiêu
Thiết kế test case cho Form theo hình Bài 4: **Add Organization Unit** có kết nối **SQL Server**.

Các trường trên Form:
- **Unit Id** (không bắt buộc, nếu nhập thì phải **UNIQUE**, 1–20 ký tự, không được toàn khoảng trắng)
- **Name*** (bắt buộc, **UNIQUE**, 1–100 ký tự, không được toàn khoảng trắng)
- **Description** (không bắt buộc, tối đa 400 ký tự)

## 2. Kịch bản kiểm thử

| ID kịch bản | Mô tả |
|-------------|--------|
| KB01 | Kết nối SQL Server và load dữ liệu |
| KB02 | Thêm Organization Unit (Create) |
| KB03 | Sửa Organization Unit (Update) |
| KB04 | Xóa Organization Unit (Delete) |
| KB05 | Lỗi kết nối SQL Server |
| KB06 | Validate nhập liệu (NOT NULL, UNIQUE, độ dài) |

---

## 3. Bảng test case

| TC_ID | Kịch bản | Mô tả test case | Đầu vào | Kết quả mong đợi | Ưu tiên |
|-------|----------|-----------------|---------|------------------|---------|
| TC01 | KB01 | Mở form khi SQL Server chạy, kết nối đúng | Connection OK | Load form + load dữ liệu từ `OrganizationUnit` thành công | Cao |
| TC02 | KB05 | Mở form khi SQL Server tắt / sai server | Connection FAIL | Thông báo lỗi kết nối, không crash | Cao |
| TC03 | KB02 | Create hợp lệ (Unit Id có) | Unit Id=OU-010, Name=IT, Desc=Hợp lệ | Lưu thành công, SELECT thấy bản ghi | Cao |
| TC04 | KB02 | Create hợp lệ (Unit Id rỗng) | Unit Id="", Name=HR, Desc="" | Lưu thành công (UnitCode NULL/empty), SELECT thấy bản ghi | Trung bình |
| TC05 | KB06 | Name rỗng (bắt buộc) | Name="" | Báo lỗi validation / DB reject (NOT NULL / CHECK), không lưu | Cao |
| TC06 | KB06 | Name chỉ khoảng trắng | Name="   " | Báo lỗi, không lưu | Cao |
| TC07 | KB06 | Name quá dài >100 | Name=101 ký tự | Báo lỗi, không lưu | Cao |
| TC08 | KB06 | Unit Id quá dài >20 | Unit Id=21 ký tự | Báo lỗi, không lưu | Trung bình |
| TC09 | KB06 | Trùng Unit Id (UNIQUE) | Nhập Unit Id đã tồn tại | Báo lỗi trùng, không lưu | Cao |
| TC10 | KB06 | Trùng Name (UNIQUE) | Nhập Name đã tồn tại | Báo lỗi trùng, không lưu | Cao |
| TC11 | KB03 | Update hợp lệ | Sửa Description hợp lệ (<=400) | Cập nhật thành công, SELECT thấy dữ liệu mới | Trung bình |
| TC12 | KB03 | Update Description quá dài >400 | Desc=401 ký tự | Báo lỗi, không cập nhật | Trung bình |
| TC13 | KB04 | Delete bản ghi tồn tại | Chọn bản ghi, bấm Save/Delete theo UI | Xóa thành công, SELECT không còn bản ghi | Trung bình |

---

## 4. Điều kiện tiền đề
- Đã chạy file `Bai4/SQL_Bai4.sql` trong SSMS để tạo bảng `dbo.OrganizationUnit`.
- Có SQL Server instance (ví dụ: `DESKTOP-LGTP02P`) và database (ví dụ: `Lab6`).

## 5. Cách thực thi và tái lập
- Với mỗi TC: ghi rõ bước thao tác trên Form, dữ liệu nhập, và kiểm tra bằng câu lệnh:
  - `SELECT * FROM dbo.OrganizationUnit ORDER BY OrgUnitId DESC;`
- Nếu phát hiện lỗi: ghi vào `BugReport_Bai4.md` kèm **TC_ID**, dữ liệu đầu vào, và kết quả SELECT để dễ tái lập.
