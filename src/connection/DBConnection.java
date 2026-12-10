package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String HOST =
            System.getenv("DB_HOST");

    private static final String PORT =
            System.getenv("DB_PORT");

    private static final String DATABASE =
            System.getenv("DB_NAME");

    private static final String USER =
            System.getenv("DB_USER");

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (HOST == null || PORT == null ||
                DATABASE == null || USER == null ||
                PASSWORD == null) {

            throw new SQLException(
                    "Cloud database configuration missing!"
            );
        }

        String url = "jdbc:mysql://" + HOST + ":" + PORT +
                "/" + DATABASE +
                "?sslMode=REQUIRED&serverTimezone=UTC";

        return DriverManager.getConnection(url, USER, PASSWORD);
    }
}