package studentdbms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates Oracle database connections using environment variables.
 *
 * Required environment variables:
 *   STUDENT_DB_URL
 *   STUDENT_DB_USERNAME
 *   STUDENT_DB_PASSWORD
 */
public class DBConnection {

    private static final String DEFAULT_URL =
            "jdbc:oracle:thin:@localhost:1521:XE";

    public static Connection getConnection() {
        String url = getEnv("STUDENT_DB_URL", DEFAULT_URL);
        String username = getEnv("STUDENT_DB_USERNAME", null);
        String password = getEnv("STUDENT_DB_PASSWORD", null);

        if (username == null || password == null) {
            System.err.println(
                    "Database credentials are missing. Set STUDENT_DB_USERNAME "
                    + "and STUDENT_DB_PASSWORD environment variables."
            );
            return null;
        }

        try {
            Class.forName("oracle.jdbc.OracleDriver");
            return DriverManager.getConnection(url, username, password);
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Unable to connect to the Oracle database: "
                    + e.getMessage());
            return null;
        }
    }

    private static String getEnv(String name, String defaultValue) {
        String value = System.getenv(name);
        return (value == null || value.trim().isEmpty())
                ? defaultValue
                : value.trim();
    }
}
