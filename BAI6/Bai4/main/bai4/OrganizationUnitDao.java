package bai4;

import lab6.db.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrganizationUnitDao {

    private static final String INSERT_SQL = "INSERT INTO dbo.OrganizationUnit (UnitCode, [Name], [Description]) VALUES (?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE dbo.OrganizationUnit SET UnitCode = ?, [Name] = ?, [Description] = ? WHERE OrgUnitId = ?";
    private static final String DELETE_SQL = "DELETE FROM dbo.OrganizationUnit WHERE OrgUnitId = ?";
    private static final String SELECT_SQL = "SELECT OrgUnitId, UnitCode, [Name], [Description], CreatedAt FROM dbo.OrganizationUnit ORDER BY OrgUnitId DESC";

    public OrganizationUnit insert(OrganizationUnit unit) throws SQLException {
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, emptyToNull(unit.getUnitCode()));
            ps.setString(2, unit.getName());
            ps.setString(3, emptyToNull(unit.getDescription()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    unit.setOrgUnitId(rs.getInt(1));
                }
            }
            return unit;
        }
    }

    public void update(OrganizationUnit unit) throws SQLException {
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {
            ps.setString(1, emptyToNull(unit.getUnitCode()));
            ps.setString(2, unit.getName());
            ps.setString(3, emptyToNull(unit.getDescription()));
            ps.setInt(4, unit.getOrgUnitId());
            ps.executeUpdate();
        }
    }

    public void delete(int orgUnitId) throws SQLException {
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {
            ps.setInt(1, orgUnitId);
            ps.executeUpdate();
        }
    }

    public List<OrganizationUnit> findAll() throws SQLException {
        List<OrganizationUnit> units = new ArrayList<>();
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                OrganizationUnit unit = new OrganizationUnit();
                unit.setOrgUnitId(rs.getInt("OrgUnitId"));
                unit.setUnitCode(rs.getString("UnitCode"));
                unit.setName(rs.getString("Name"));
                unit.setDescription(rs.getString("Description"));
                units.add(unit);
            }
        }
        return units;
    }

    private String emptyToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
