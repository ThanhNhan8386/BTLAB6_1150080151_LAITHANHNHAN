/*
 BÀI 5 – Ví dụ code Java (JDBC) kết nối SQL Server

 ⚠️ QUAN TRỌNG:
 - KHÔNG tạo database trực tiếp trong code.
 - Code chỉ gồm: chuỗi kết nối + ví dụ INSERT/SELECT.
 - Bạn tự chạy file SQL_Bai5.sql trong SSMS trước.
*/

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DbExample_Bai5 {

    // ====== Chuỗi kết nối SQL Server (SỬA LẠI CHO ĐÚNG MÁY CỦA BẠN) ======
    private static final String SERVER = "DESKTOP-LGTP02P";
    private static final String PORT = "1433";
    private static final String DATABASE = "lab6";

    private static final String USER = "sa";
    private static final String PASSWORD = "your_password_here";

    private static final String JDBC_URL =
            "jdbc:sqlserver://" + SERVER + ":" + PORT + ";" +
            "databaseName=" + DATABASE + ";" +
            "encrypt=true;" +
            "trustServerCertificate=true;" +
            "loginTimeout=5;";

    private static final String SQL_INSERT =
            "INSERT INTO dbo.JobTitle (JobTitle, [Description], JobSpecFileName, JobSpecContent, Note) " +
            "VALUES (?, ?, ?, ?, ?)";

    private static final String SQL_SELECT =
            "SELECT JobTitleId, JobTitle, [Description], JobSpecFileName, DATALENGTH(JobSpecContent) AS SizeBytes, Note " +
            "FROM dbo.JobTitle ORDER BY JobTitleId DESC";

    public static void main(String[] args) throws Exception {
        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD)) {

            // INSERT dữ liệu hợp lệ (JobSpecContent = 0 byte => 0KB hợp lệ)
            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {
                ps.setString(1, "QA Engineer");
                ps.setString(2, ""); // Description rỗng hợp lệ theo đề
                ps.setString(3, "spec.pdf");
                ps.setBytes(4, new byte[0]); // 0KB
                ps.setString(5, ""); // Note rỗng hợp lệ
                ps.executeUpdate();
            }

            // SELECT dữ liệu
            try (PreparedStatement ps = conn.prepareStatement(SQL_SELECT);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("JobTitleId") + " | " +
                        rs.getString("JobTitle") + " | " +
                        rs.getInt("SizeBytes") + " bytes"
                    );
                }
            }
        }
    }
}

