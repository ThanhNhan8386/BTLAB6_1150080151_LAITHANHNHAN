# BÀI 5 – TEST CASE MÀN HÌNH "ADD JOB TITLE"

## 1. Mục tiêu
Thiết kế test case cho màn hình "Add Job Title" áp dụng **phân vùng tương đương** và **giá trị biên**.

## 2. Bảng mô tả trường (theo đề bài)

| Trường | Mô tả | Ràng buộc (theo đề) |
|--------|--------|----------------------|
| Job Title | Tiêu đề công việc | Bắt buộc, độ dài 1–100 ký tự |
| Description | Mô tả | Cho phép rỗng, hoặc 1–400 ký tự; >400 không hợp lệ |
| Job Specification (file) | File đính kèm | 0KB hợp lệ; 1–1024KB hợp lệ; >1024KB không hợp lệ |
| Note | Ghi chú | Cho phép rỗng, hoặc 1–400 ký tự; >400 không hợp lệ |

---

## 3. Phân vùng tương đương & giá trị biên (đúng 12 trường hợp đề bài)

### Job Title
- **Phân vùng:** Rỗng (không hợp lệ) | Hợp lệ (1–100) | Quá dài (>100)
- **Giá trị biên:** 0, 1, 100, 101 ký tự

### Description
- **Phân vùng:** Rỗng | Hợp lệ (1–400) | Quá dài (>400)
- **Giá trị biên:** 0, 1, 400, 401 ký tự

### Job Specification (file)
- **Phân vùng:** 0KB | (0KB, 1024KB] | >1024KB
- **Giá trị biên:** 0KB, 1KB, 1024KB, 1025KB

### Note
- **Phân vùng:** Rỗng | Hợp lệ (1–400) | Quá dài (>400)
- **Giá trị biên:** 0, 1, 400, 401 ký tự

---

## 4. Bảng test case (dạng bảng – đủ 12 trường hợp theo đề)

| TC_ID | Trường kiểm tra | Phân vùng / Giá trị biên | Đầu vào | Kết quả mong đợi | Ưu tiên |
|-------|------------------|---------------------------|---------|------------------|---------|
| TC01 | Job Title | Rỗng (0 ký tự) | Job Title = "" | Báo lỗi, không lưu | Cao |
| TC02 | Job Title | Hợp lệ (1 ký tự) | Job Title = "A" | Lưu thành công | Cao |
| TC03 | Job Title | Không hợp lệ (>100) | Job Title = chuỗi 101 ký tự | Báo lỗi, không lưu | Cao |
| TC04 | Description | Rỗng | Description = "" | Lưu thành công | Trung bình |
| TC05 | Description | Hợp lệ (1 ký tự) | Description = "A" | Lưu thành công | Trung bình |
| TC06 | Description | Không hợp lệ (>400) | Description = chuỗi 401 ký tự | Báo lỗi, không lưu | Cao |
| TC07 | Job Specification | 0KB (hợp lệ) | File 0KB | Lưu thành công | Trung bình |
| TC08 | Job Specification | Hợp lệ (1KB) | File 1KB | Lưu thành công | Cao |
| TC09 | Job Specification | Không hợp lệ (>1024KB) | File 1025KB | Báo lỗi, không lưu | Cao |
| TC10 | Note | Rỗng | Note = "" | Lưu thành công | Trung bình |
| TC11 | Note | Hợp lệ (1 ký tự) | Note = "A" | Lưu thành công | Trung bình |
| TC12 | Note | Không hợp lệ (>400) | Note = chuỗi 401 ký tự | Báo lỗi, không lưu | Cao |

---

## 5. Bao phủ (đúng theo đề)
- **Job Title**: rỗng / hợp lệ / quá dài (TC01–TC03)
- **Description**: rỗng / hợp lệ / quá dài (TC04–TC06)
- **Job Specification**: 0KB / hợp lệ / quá lớn (TC07–TC09)
- **Note**: rỗng / hợp lệ / quá dài (TC10–TC12)

## 6. Điều kiện tiền đề
- Màn hình "Add Job Title" đã mở.
- Có quyền thêm Job Title và (nếu có) kết nối CSDL ổn định.
