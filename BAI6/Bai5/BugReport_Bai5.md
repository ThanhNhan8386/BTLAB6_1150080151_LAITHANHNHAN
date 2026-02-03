# BÀI 5 – BÁO CÁO LỖI (BUG REPORT) – ADD JOB TITLE

## Mẫu báo cáo lỗi

| Trường | Nội dung |
|--------|----------|
| **Bug ID** | BUG-Bai5-001 |
| **Liên quan TC** | TC04 |
| **Tiêu đề** | Nhập Job Title 101 ký tự vẫn lưu được, không báo lỗi |
| **Mức độ** | Trung bình |
| **Môi trường** | Win 10, trình duyệt Chrome, ứng dụng Web |
| **Các bước tái lập** | 1. Mở màn hình Add Job Title. 2. Nhập Job Title = chuỗi 101 ký tự. 3. Điền các trường bắt buộc khác (nếu có). 4. Bấm Lưu. |
| **Kết quả mong đợi** | Thông báo lỗi "Job Title không được quá 100 ký tự", không lưu. |
| **Kết quả thực tế** | Form lưu thành công, dữ liệu ghi vào DB vượt độ dài cho phép. |
| **Trạng thái** | Mở / Đã sửa / Đã đóng |

---

## Bảng báo cáo lỗi (tổng hợp)

| Bug ID | TC_ID | Tiêu đề | Mức độ | Trạng thái |
|--------|-------|---------|--------|------------|
| BUG-Bai5-001 | TC04 | Nhập Job Title 101 ký tự vẫn lưu được | Trung bình | Mẫu – điền khi có lỗi thực tế |
| *(Thêm dòng mới khi phát hiện lỗi)* | | | | |

---

## Hướng dẫn tái lập lỗi
1. Ghi đúng **TC_ID** và **các bước** trong TestCase_Bai5.md.
2. Ghi **dữ liệu nhập** (chuỗi độ dài, kích thước file, định dạng file).
3. Đính kèm **screenshot** hoặc **log** thông báo lỗi / kết quả lưu.
4. Cập nhật bảng trên và TestSummary_Bai5.md.
