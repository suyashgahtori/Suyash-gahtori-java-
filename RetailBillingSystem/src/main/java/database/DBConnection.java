package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3307/retail_billing"
                    + "?useSSL=false&allowPublicKeyRetrieval=true";

    private static final String USER = "appuser";

    private static final String PASSWORD = "app123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}