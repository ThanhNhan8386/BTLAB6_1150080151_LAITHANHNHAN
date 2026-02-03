# BÀI 5 – BẢNG TÓM TẮT KIỂM THỬ – ADD JOB TITLE

## 1. Tổng quan

| Hạng mục | Số lượng |
|----------|----------|
| Tổng số test case | 12 |
| Đã thực thi | 0 *(điền sau khi chạy test)* |
| Pass | 0 |
| Fail | 0 |
| Blocked | 0 |
| Chưa chạy | 12 |

---

## 2. Tóm tắt theo nhóm (đúng 12 trường hợp theo đề)

| Nhóm | Số TC | Pass | Fail | Blocked | Chưa chạy |
|------|-------|------|------|---------|-----------|
| Job Title (rỗng / hợp lệ / quá dài) | 3 | 0 | 0 | 0 | 3 |
| Description (rỗng / hợp lệ / quá dài) | 3 | 0 | 0 | 0 | 3 |
| Job Specification (0KB / hợp lệ / quá lớn) | 3 | 0 | 0 | 0 | 3 |
| Note (rỗng / hợp lệ / quá dài) | 3 | 0 | 0 | 0 | 3 |

---

## 3. Bao phủ yêu cầu
- **Rỗng:** Đã có TC cho Job Title, Description, không file, Note.
- **Hợp lệ:** Đã có TC cho từng trường và tổ hợp đầy đủ.
- **Quá dài:** Job Title, Description, Note.
- **File quá lớn / sai định dạng:** Đã có TC tương ứng.

---

## 4. Tóm tắt lỗi (liên kết Bug Report)

| Bug ID | Mức độ | Trạng thái |
|--------|--------|------------|
| BUG-Bai5-001 | Trung bình | Mẫu *(cập nhật khi có lỗi thực tế)* |

---

## 5. Kết luận
- Test case thiết kế theo **phân vùng tương đương** và **giá trị biên** cho Job Title, Description, Job Specification (file), Note.
- Bao phủ: rỗng, hợp lệ, quá dài, file quá lớn, sai định dạng.
- Sau khi chạy test, cập nhật số liệu và báo cáo lỗi vào BugReport_Bai5.md.
