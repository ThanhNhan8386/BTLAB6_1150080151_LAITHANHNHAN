package lab6.db;

import lab6.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.SQLException;

public final class DatabaseManager {

    private static final DatabaseConfig CONFIG = new DatabaseConfig();

    private DatabaseManager() {
    }

    public static DatabaseConfig getConfig() {
        return CONFIG;
    }

    public static Connection openConnection() throws SQLException {
        SqlServerConnector connector = new SqlServerConnector(
                CONFIG.getServer(),
                CONFIG.getPort(),
                CONFIG.getInstanceName(),
                CONFIG.getDatabase(),
                CONFIG.isIntegratedSecurity(),
                CONFIG.isEncrypt(),
                CONFIG.isTrustServerCertificate(),
                CONFIG.getLoginTimeoutSeconds(),
                CONFIG.getUsername(),
                CONFIG.getPassword()
        );
        return connector.open();
    }
}
