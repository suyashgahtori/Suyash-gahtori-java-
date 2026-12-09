import database.DBConnection;
import java.sql.Connection;
import java.sql.SQLException;

public class DBTest {

    public static void main(String[] args) {
        try (Connection con = DBConnection.getConnection()) {
            System.out.println("MySQL Connected Successfully!");
        } catch (SQLException e) {
            System.err.println("MySQL connection failed: " + e.getMessage());
            System.exit(1);
        }
    }
}