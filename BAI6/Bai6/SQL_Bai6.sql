/*
 BÀI 6 – SQL Server Script (copy/paste vào SSMS)

 Form theo hình Bài 6 (User Edition):
 - Username
 - Password
 - Fullname
 - Email
 Nút thao tác: Create / Update / Delete / Reset

 Lưu ý:
 - KHÔNG tạo database trong code.
 - Bạn tự tạo DB trước (ví dụ: Lab6) rồi chạy script này.
*/

/* =========================================================
   1) CREATE TABLE
   ========================================================= */

IF OBJECT_ID(N'dbo.AppUser', N'U') IS NOT NULL
BEGIN
    DROP TABLE dbo.AppUser;
END
GO

CREATE TABLE dbo.AppUser (
    UserId     INT IDENTITY(1,1) NOT NULL CONSTRAINT PK_AppUser PRIMARY KEY,

    Username   NVARCHAR(50) NOT NULL,
    [Password] NVARCHAR(100) NOT NULL,
    Fullname   NVARCHAR(100) NULL,
    Email      NVARCHAR(255) NULL,
    CreatedAt  DATETIME2(0) NOT NULL CONSTRAINT DF_AppUser_CreatedAt DEFAULT SYSUTCDATETIME(),

    CONSTRAINT UQ_AppUser_Username UNIQUE (Username),
    CONSTRAINT UQ_AppUser_Email UNIQUE (Email),

    -- Ràng buộc dữ liệu (validation cơ bản, dễ copy/paste)
    CONSTRAINT CK_AppUser_Username_Len
        CHECK (LEN(LTRIM(RTRIM(Username))) BETWEEN 3 AND 50),

    CONSTRAINT CK_AppUser_Password_Len
        CHECK (LEN([Password]) BETWEEN 1 AND 100),

    CONSTRAINT CK_AppUser_Fullname_Len
        CHECK (Fullname IS NULL OR LEN(Fullname) <= 100),

    CONSTRAINT CK_AppUser_Email_Format
        CHECK (Email IS NULL OR (LEN(Email) <= 255 AND Email LIKE '%_@_%._%'))
);
GO

/* =========================================================
   2) INSERT DỮ LIỆU MẪU
   ========================================================= */

INSERT INTO dbo.AppUser (Username, [Password], Fullname, Email)
VALUES
 (N'admin', N'123', N'Văn Tèo', N'admin@gmail.com'),
 (N'user01', N'123', N'Nguyễn Văn A', N'user01@gmail.com');
GO

/* =========================================================
   3) SELECT MẪU
   ========================================================= */

SELECT UserId, Username, [Password], Fullname, Email, CreatedAt
FROM dbo.AppUser
ORDER BY UserId DESC;
GO

