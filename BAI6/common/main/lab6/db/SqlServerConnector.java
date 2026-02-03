package lab6.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SqlServerConnector {

    private final String server;
    private final String port;
    private final String instanceName;
    private final String database;
    private final boolean integratedSecurity;
    private final boolean encrypt;
    private final boolean trustServerCertificate;
    private final int loginTimeoutSeconds;
    private final String username;
    private final String password;

    public SqlServerConnector(String server,
                              String port,
                              String instanceName,
                              String database,
                              boolean integratedSecurity,
                              boolean encrypt,
                              boolean trustServerCertificate,
                              int loginTimeoutSeconds,
                              String username,
                              String password) {
        this.server = server;
        this.port = port == null ? "1433" : port;
        this.instanceName = instanceName;
        this.database = database;
        this.integratedSecurity = integratedSecurity;
        this.encrypt = encrypt;
        this.trustServerCertificate = trustServerCertificate;
        this.loginTimeoutSeconds = loginTimeoutSeconds <= 0 ? 5 : loginTimeoutSeconds;
        this.username = username;
        this.password = password;
    }

    public Connection open() throws SQLException {
        StringBuilder builder = new StringBuilder("jdbc:sqlserver://")
                .append(server);
        if (instanceName != null && !instanceName.trim().isEmpty()) {
            builder.append("\\").append(instanceName.trim());
        } else {
            builder.append(":").append(port);
        }
        builder.append(";databaseName=").append(database);
        builder.append(";encrypt=").append(encrypt);
        builder.append(";trustServerCertificate=").append(trustServerCertificate);
        builder.append(";loginTimeout=").append(loginTimeoutSeconds).append(";");

        if (integratedSecurity) {
            builder.append("integratedSecurity=true;");
            return DriverManager.getConnection(builder.toString());
        }
        return DriverManager.getConnection(builder.toString(), username, password);
    }
}
