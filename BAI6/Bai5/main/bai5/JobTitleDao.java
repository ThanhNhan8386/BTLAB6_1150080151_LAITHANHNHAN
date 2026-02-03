package bai5;

import lab6.db.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JobTitleDao {

    private static final String INSERT_SQL = "INSERT INTO dbo.JobTitle (JobTitle, [Description], JobSpecFileName, JobSpecContent, Note) VALUES (?, ?, ?, ?, ?)";
    private static final String SELECT_SQL = "SELECT JobTitleId, JobTitle, [Description], JobSpecFileName, DATALENGTH(JobSpecContent) AS SizeBytes, Note, CreatedAt FROM dbo.JobTitle ORDER BY JobTitleId DESC";

    public JobTitle insert(JobTitle jobTitle) throws SQLException {
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, jobTitle.getJobTitle());
            ps.setString(2, emptyToNull(jobTitle.getDescription()));
            ps.setString(3, emptyToNull(jobTitle.getJobSpecFileName()));
            ps.setBytes(4, jobTitle.getJobSpecContent());
            ps.setString(5, emptyToNull(jobTitle.getNote()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    jobTitle.setJobTitleId(rs.getInt(1));
                }
            }
            return jobTitle;
        }
    }

    public List<JobTitle> findAll() throws SQLException {
        List<JobTitle> items = new ArrayList<>();
        try (Connection conn = DatabaseManager.openConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_SQL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                JobTitle jobTitle = new JobTitle();
                jobTitle.setJobTitleId(rs.getInt("JobTitleId"));
                jobTitle.setJobTitle(rs.getString("JobTitle"));
                jobTitle.setDescription(rs.getString("Description"));
                jobTitle.setJobSpecFileName(rs.getString("JobSpecFileName"));
                jobTitle.setNote(rs.getString("Note"));
                if (rs.getTimestamp("CreatedAt") != null) {
                    jobTitle.setCreatedAt(rs.getTimestamp("CreatedAt").toLocalDateTime());
                }
                jobTitle.setJobSpecSizeBytes(rs.getLong("SizeBytes"));
                items.add(jobTitle);
            }
        }
        return items;
    }

    private String emptyToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
