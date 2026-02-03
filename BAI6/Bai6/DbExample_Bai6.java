/*
 BÀI 6 – Ví dụ code Java (JDBC) kết nối SQL Server
 Form: User Edition (Create/Update/Delete/Reset)

 ⚠️ QUAN TRỌNG:
 - KHÔNG tạo database trực tiếp trong code.
 - Code chỉ gồm: chuỗi kết nối SQL Server + ví dụ INSERT/SELECT.
 - Bạn tự chạy file SQL_Bai6.sql trong SSMS trước.
*/

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DbExample_Bai6 {

    // ====== Chuỗi kết nối SQL Server (SỬA LẠI CHO ĐÚNG MÁY CỦA BẠN) ======
    private static final String SERVER = "DESKTOP-LGTP02P";
    private static final String PORT = "1433";
    private static final String DATABASE = "Lab6";

    private static final String USER = "sa";
    private static final String PASSWORD = "your_password_here";

    private static final String JDBC_URL =
            "jdbc:sqlserver://" + SERVER + ":" + PORT + ";" +
            "databaseName=" + DATABASE + ";" +
            "encrypt=true;" +
            "trustServerCertificate=true;" +
            "loginTimeout=5;";

    private static final String SQL_INSERT =
            "INSERT INTO dbo.AppUser (Username, [Password], Fullname, Email) VALUES (?, ?, ?, ?)";

    private static final String SQL_SELECT =
            "SELECT UserId, Username, Fullname, Email FROM dbo.AppUser ORDER BY UserId DESC";

    public static void main(String[] args) throws Exception {
        try (Connection conn = DriverManager.getConnection(JDBC_URL, USER, PASSWORD)) {

            // INSERT mẫu (dữ liệu hợp lệ)
            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {
                ps.setString(1, "user02");
                ps.setString(2, "123");
                ps.setString(3, "Trần Thị B");
                ps.setString(4, "user02@gmail.com");
                ps.executeUpdate();
            }

            // SELECT mẫu
            try (PreparedStatement ps = conn.prepareStatement(SQL_SELECT);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                        rs.getInt("UserId") + " | " +
                        rs.getString("Username") + " | " +
                        rs.getString("Email")
                    );
                }
            }
        }
    }
}

