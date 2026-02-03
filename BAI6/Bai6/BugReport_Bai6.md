# BÀI 6 – BÁO CÁO LỖI (BUG REPORT) – FORM KẾT NỐI CSDL

## Mẫu báo cáo lỗi

| Trường | Nội dung |
|--------|----------|
| **Bug ID** | BUG-Bai6-001 |
| **Liên quan TC** | TC03 |
| **Tiêu đề** | Lưu Form thành công nhưng bản ghi không có trong DB |
| **Mức độ** | Nghiêm trọng |
| **Môi trường** | Win 10, Java 8, SQL Server (SSMS) |
| **Các bước tái lập** | 1. Đăng nhập. 2. Mở Form thêm mới. 3. Nhập đủ trường bắt buộc. 4. Bấm Lưu. 5. Thông báo "Lưu thành công". 6. Kiểm tra DB: SELECT * FROM bảng. |
| **Kết quả mong đợi** | Bản ghi mới xuất hiện trong bảng với dữ liệu vừa nhập. |
| **Kết quả thực tế** | Bảng không có bản ghi mới. |
| **Trạng thái** | Mở / Đã sửa / Đã đóng |

---

## Bảng báo cáo lỗi (tổng hợp)

| Bug ID | TC_ID | Tiêu đề | Mức độ | Trạng thái |
|--------|-------|---------|--------|------------|
| BUG-Bai6-001 | TC03 | Lưu Form thành công nhưng bản ghi không có trong DB | Nghiêm trọng | Mẫu – điền khi có lỗi thực tế |
| *(Thêm dòng mới khi phát hiện lỗi)* | | | | |

---

## Hướng dẫn tái lập lỗi
1. Ghi đúng **TC_ID** và **các bước** trong TestCase_Bai6.md.
2. Ghi **dữ liệu nhập** (sao chép được càng tốt).
3. Ghi **kết quả trên màn hình** và **kết quả truy vấn DB** (screenshot hoặc log).
4. Cập nhật bảng trên và file TestSummary_Bai6.md.
