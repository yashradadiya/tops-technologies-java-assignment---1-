/* ConnectionDemo.java
 * Demonstrates establishing a JDBC connection and printing confirmation.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                System.out.println("Connection established: " + (conn != null && !conn.isClosed()));
            }
        } catch (ClassNotFoundException e) {
            System.out.println("JDBC Driver class not found.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
