package bai6;

import lab6.db.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AppUserDao {

    private static final String INSERT_SQL = "INSERT INTO dbo.AppUser (Username, [Password], Fullname, Email) VALUES (?, ?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE dbo.AppUser SET Username = ?, [Password] = ?, Fullname = ?, Email = ? WHERE UserId = ?";
    private static final String DELETE_SQL = "DELETE FROM dbo.AppUser WHERE UserId = ?";
    private static final String SELECT_SQL = "SELECT UserId, Username, [Password], Fullname, Email FROM dbo.AppUser ORDER BY UserId DESC";

    public AppUser insert(AppUser user) throws SQLException {
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, emptyToNull(user.getFullname()));
            ps.setString(4, emptyToNull(user.getEmail()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    user.setUserId(rs.getInt(1));
                }
            }
            return user;
        }
    }

    public void update(AppUser user) throws SQLException {
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, emptyToNull(user.getFullname()));
            ps.setString(4, emptyToNull(user.getEmail()));
            ps.setInt(5, user.getUserId());
            ps.executeUpdate();
        }
    }

    public void delete(int userId) throws SQLException {
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, userId);
            ps.executeUpdate();
        }
    }

    public List<AppUser> findAll() throws SQLException {
        List<AppUser> users = new ArrayList<>();
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                AppUser user = new AppUser();
                user.setUserId(rs.getInt("UserId"));
                user.setUsername(rs.getString("Username"));
                user.setPassword(rs.getString("Password"));
                user.setFullname(rs.getString("Fullname"));
                user.setEmail(rs.getString("Email"));
                users.add(user);
            }
        }
        return users;
    }

    private String emptyToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
