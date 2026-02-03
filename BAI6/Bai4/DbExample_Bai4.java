/*
 BÀI 4 – Ví dụ code Java (JDBC) kết nối SQL Server
 SỬ DỤNG WINDOWS AUTHENTICATION

 ⚠️ LƯU Ý QUAN TRỌNG:
 - KHÔNG tạo database trong code
 - Database đã tồn tại: lab6
 - Kết nối bằng Windows Authentication (Integrated Security)
 - Cần cài Microsoft JDBC Driver + sqljdbc_auth.dll
*/

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DbExample_Bai4 {

    // ====== 1) THÔNG TIN SQL SERVER ======
    // Theo đúng ảnh bạn gửi
    private static final String SERVER = "DESKTOP-LGTP02P";
    private static final String PORT = "1433";
    private static final String DATABASE = "lab6";

    // ====== 2) CHUỖI KẾT NỐI WINDOWS AUTHENTICATION ======
    private static final String JDBC_URL =
            "jdbc:sqlserver://" + SERVER + ":" + PORT + ";" +
                    "databaseName=" + DATABASE + ";" +
                    "integratedSecurity=true;" +
                    "encrypt=true;" +
                    "trustServerCertificate=true;" +
                    "loginTimeout=5;";

    // ====== 3) QUERY MẪU ======
    private static final String SQL_INSERT =
            "INSERT INTO dbo.OrganizationUnit (UnitCode, [Name], [Description]) " +
                    "VALUES (?, ?, ?)";

    private static final String SQL_SELECT =
            "SELECT OrgUnitId, UnitCode, [Name], [Description], CreatedAt " +
                    "FROM dbo.OrganizationUnit ORDER BY OrgUnitId DESC";

    public static void main(String[] args) {
        try (
                // MỞ KẾT NỐI (KHÔNG USER / PASSWORD)
                Connection conn = DriverManager.getConnection(JDBC_URL)
        ) {
            // INSERT mẫu
            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {
                ps.setString(1, "OU-004");
                ps.setString(2, "Human Resources");
                ps.setString(3, "Phòng nhân sự");
                ps.executeUpdate();
            }

            // SELECT mẫu
            try (
                    PreparedStatement ps = conn.prepareStatement(SQL_SELECT);
                    ResultSet rs = ps.executeQuery()
            ) {
                while (rs.next()) {
                    System.out.println(
                            rs.getInt("OrgUnitId") + " | " +
                                    rs.getString("UnitCode") + " | " +
                                    rs.getString("Name") + " | " +
                                    rs.getString("Description")
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
