import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC";
    private static final String DB_NAME = "personal_info_system";
    private static final String USER = "root";      // Change if different
    private static final String PASSWORD = "root";  // Change if different

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load MySQL driver
            // Connect to MySQL server (not yet to database)
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // Create database if it doesn't exist
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB_NAME);
            }

            // Connect to the specific database
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/" + DB_NAME + "?useSSL=false&serverTimezone=UTC", USER, PASSWORD);

            // Create table if it doesn't exist
            String createTable = "CREATE TABLE IF NOT EXISTS info ("
                    + "id INT AUTO_INCREMENT PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "age INT NOT NULL, "
                    + "address VARCHAR(255))";
            try (Statement stmt = conn.createStatement()) {
                stmt.executeUpdate(createTable);
            }

            return conn;
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "MySQL Driver not found: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Connection Failed: " + e.getMessage());
            return null;
        }
    }
}
