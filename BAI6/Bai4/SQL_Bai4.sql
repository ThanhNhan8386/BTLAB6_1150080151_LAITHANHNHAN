/*
 BÀI 4 – SQL Server Script (copy/paste vào SSMS)
 Form theo hình: "Add Organization Unit"
 Trường: Unit Id (không bắt buộc), Name (bắt buộc), Description (không bắt buộc)

 Lưu ý:
 - KHÔNG tạo database trong code.
 - Bạn tự tạo DB trước (ví dụ: Lab6) rồi chạy script này trong đúng database đó.
*/

/* =========================================================
   1) CREATE TABLE
   ========================================================= */

IF OBJECT_ID(N'dbo.OrganizationUnit', N'U') IS NOT NULL
BEGIN
    DROP TABLE dbo.OrganizationUnit;
END
GO

CREATE TABLE dbo.OrganizationUnit (
    OrgUnitId     INT IDENTITY(1,1) NOT NULL CONSTRAINT PK_OrganizationUnit PRIMARY KEY,

    -- Unit Id theo form (có thể để trống). Nếu nhập thì phải UNIQUE.
    UnitCode      NVARCHAR(20) NULL,

    -- Name* theo form (bắt buộc)
    [Name]        NVARCHAR(100) NOT NULL,

    -- Description (tùy chọn)
    [Description] NVARCHAR(400) NULL,

    CreatedAt     DATETIME2(0) NOT NULL CONSTRAINT DF_OrganizationUnit_CreatedAt DEFAULT SYSUTCDATETIME(),

    CONSTRAINT UQ_OrganizationUnit_UnitCode UNIQUE (UnitCode),
    CONSTRAINT UQ_OrganizationUnit_Name UNIQUE ([Name]),

    -- Ràng buộc độ dài + không cho chuỗi toàn khoảng trắng ở Name
    CONSTRAINT CK_OrganizationUnit_UnitCode_Len
        CHECK (UnitCode IS NULL OR (LEN(UnitCode) BETWEEN 1 AND 20 AND LEN(LTRIM(RTRIM(UnitCode))) BETWEEN 1 AND 20)),

    CONSTRAINT CK_OrganizationUnit_Name_Len
        CHECK (LEN([Name]) BETWEEN 1 AND 100 AND LEN(LTRIM(RTRIM([Name]))) BETWEEN 1 AND 100),

    CONSTRAINT CK_OrganizationUnit_Description_Len
        CHECK ([Description] IS NULL OR LEN([Description]) <= 400)
);
GO

/* =========================================================
   2) INSERT DỮ LIỆU MẪU
   ========================================================= */

INSERT INTO dbo.OrganizationUnit (UnitCode, [Name], [Description])
VALUES
 (N'OU-001', N'IT Department', N'Đơn vị CNTT'),
 (N'OU-002', N'HR Department', N'Đơn vị nhân sự');
GO

/* =========================================================
   3) SELECT MẪU (để kiểm tra dữ liệu)
   ========================================================= */

SELECT OrgUnitId, UnitCode, [Name], [Description], CreatedAt
FROM dbo.OrganizationUnit
ORDER BY OrgUnitId DESC;
GO

