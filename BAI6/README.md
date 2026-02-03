# LAB 6 – KIỂM THỬ PHẦN MỀM (JUnit)

Project Java sử dụng JUnit 4, cấu trúc theo từng bài: **Bai1**, **Bai2**, **Bai3**, **Bai4**, **Bai5**, **Bai6**.

---

## Cấu trúc thư mục

```
lab7/
├── pom.xml                 # Maven – JUnit 4
├── README.md
├── Bai1/                   # BÀI 1 – Kiểm thử ArithmeticException
│   ├── main/bai1/
│   │   └── JunitMessage.java
│   └── test/bai1/
│       └── AirthematicTest.java
├── Bai2/                   # BÀI 2 – Kiểm thử IllegalArgumentException (Person)
│   ├── main/bai2/
│   │   └── Person.java
│   └── test/bai2/
│       ├── PersonTest_Expected.java
│       ├── PersonTest_Rule.java
│       └── PersonTest_TryCatch.java
├── Bai3/                   # BÀI 3 – ErrorCollector
│   └── test/bai3/
│       ├── ErrorCollectorExample.java
│       └── TestRunner.java
├── Bai4/                   # BÀI 4 – Test case Form + CSDL
│   ├── TestCase_Bai4.md
│   ├── BugReport_Bai4.md
│   └── TestSummary_Bai4.md
├── Bai5/                   # BÀI 5 – Test case Add Job Title (phân vùng tương đương & giá trị biên)
│   ├── TestCase_Bai5.md
│   ├── BugReport_Bai5.md
│   └── TestSummary_Bai5.md
└── Bai6/                   # BÀI 6 – Test case Form + CSDL (tóm tắt)
    ├── TestCase_Bai6.md
    ├── BugReport_Bai6.md
    └── TestSummary_Bai6.md
```

---

## Yêu cầu

- Java 8+
- Maven 3.6+

---

## Chạy test

```bash
mvn test
```

Chạy class TestRunner (Bai3) từ IDE hoặc:

```bash
mvn test -Dtest=bai3.TestRunner
```

(Lưu ý: TestRunner là class main; để chạy toàn bộ JUnit thì dùng `mvn test`.)

---

## Nội dung từng bài

| Bài | Nội dung |
|-----|----------|
| **Bai1** | Class JunitMessage (chia hai số), AirthematicTest với `@Test(expected = ArithmeticException.class)`. |
| **Bai2** | Class Person (name, age), 3 cách kiểm thử ngoại lệ: Expected, Rule, TryCatch. |
| **Bai3** | ErrorCollector thu thập nhiều lỗi trong 1 test, TestRunner chạy test. |
| **Bai4** | Test case Form có kết nối CSDL (bảng TC, Bug Report, Test Summary). |
| **Bai5** | Test case màn hình Add Job Title (phân vùng tương đương & giá trị biên). |
| **Bai6** | Test case Form có kết nối CSDL (bảng TC, Bug Report, Test Summary). |

---

## Chuẩn bài nộp LAB

- Code Java dùng JUnit 4, có comment giải thích.
- Trình bày sạch sẽ, đúng cấu trúc Bai1–Bai6, không bỏ sót bài.
