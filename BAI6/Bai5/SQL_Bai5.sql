/*
 BÀI 5 – SQL Server Script (copy/paste vào SSMS)
 Form: ADD JOB TITLE

 Ràng buộc theo đề bài (phân vùng tương đương & giá trị biên):
 - Job Title: rỗng (không hợp lệ), 1..100 (hợp lệ), >100 (không hợp lệ)
 - Description: rỗng (hợp lệ), 1..400 (hợp lệ), >400 (không hợp lệ)
 - Job Specification: 0KB (hợp lệ), 1..1024KB (hợp lệ), >1024KB (không hợp lệ)
 - Note: rỗng (hợp lệ), 1..400 (hợp lệ), >400 (không hợp lệ)

 Thiết kế lưu file:
 - Lưu nội dung file vào VARBINARY(MAX) (JobSpecContent).
 - Dùng CHECK với DATALENGTH() để giới hạn ≤ 1024KB.
 - Nếu bạn chỉ muốn lưu đường dẫn file, có thể thay JobSpecContent bằng NVARCHAR(500) (file path).
*/

/* =========================================================
   1) CREATE TABLE
   ========================================================= */

IF OBJECT_ID(N'dbo.JobTitle', N'U') IS NOT NULL
BEGIN
    DROP TABLE dbo.JobTitle;
END
GO

CREATE TABLE dbo.JobTitle (
    JobTitleId        INT IDENTITY(1,1) NOT NULL CONSTRAINT PK_JobTitle PRIMARY KEY,

    JobTitle          NVARCHAR(100) NOT NULL,
    [Description]     NVARCHAR(400) NULL,

    -- Lưu tên file (tùy chọn)
    JobSpecFileName   NVARCHAR(255) NULL,

    -- Lưu nội dung file (tùy chọn). Cho phép 0 byte (0KB) hoặc <= 1024KB
    JobSpecContent    VARBINARY(MAX) NULL,

    Note              NVARCHAR(400) NULL,
    CreatedAt         DATETIME2(0) NOT NULL CONSTRAINT DF_JobTitle_CreatedAt DEFAULT SYSUTCDATETIME(),

    -- UNIQUE để tránh trùng Job Title (thực tế hay dùng)
    CONSTRAINT UQ_JobTitle_JobTitle UNIQUE (JobTitle),

    -- CHECK constraints đúng yêu cầu độ dài
    CONSTRAINT CK_JobTitle_Len
        CHECK (LEN(LTRIM(RTRIM(JobTitle))) BETWEEN 1 AND 100),

    CONSTRAINT CK_JobTitle_Description_Len
        CHECK ([Description] IS NULL OR LEN([Description]) <= 400),

    CONSTRAINT CK_JobTitle_Note_Len
        CHECK (Note IS NULL OR LEN(Note) <= 400),

    -- 1024 KB = 1024 * 1024 bytes = 1,048,576 bytes
    CONSTRAINT CK_JobTitle_JobSpec_Size
        CHECK (JobSpecContent IS NULL OR DATALENGTH(JobSpecContent) <= 1048576)
);
GO

/* =========================================================
   2) INSERT DỮ LIỆU MẪU (hợp lệ)
   ========================================================= */

INSERT INTO dbo.JobTitle (JobTitle, [Description], JobSpecFileName, JobSpecContent, Note)
VALUES
 (N'Developer', N'Mô tả ngắn', N'spec.pdf', 0x, N'Ghi chú');
GO

/* =========================================================
   3) SELECT MẪU
   ========================================================= */

SELECT JobTitleId, JobTitle, [Description], JobSpecFileName,
       DATALENGTH(JobSpecContent) AS JobSpecSizeBytes,
       Note, CreatedAt
FROM dbo.JobTitle
ORDER BY JobTitleId DESC;
GO

