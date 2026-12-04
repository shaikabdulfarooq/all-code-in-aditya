import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class testdb {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "devuser";
        String password = "devpass123";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to MySQL successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}