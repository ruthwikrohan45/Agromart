
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection connection;

    public static Connection getConnection() {

        try {
            if (connection == null || connection.isClosed()) {

                String url = PropertyUtil.getPropertyString();
                String username = PropertyUtil.getProperty("username");
                String password = PropertyUtil.getProperty("password");

                connection = DriverManager.getConnection(
                        url, username, password);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Database connection failed", e);
        }

        return connection;
    }
}
