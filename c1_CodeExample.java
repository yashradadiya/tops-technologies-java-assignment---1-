/* ConnectMySQL.java
 * Simple program to load JDBC driver and establish a connection to MySQL.
 * Default DB: testdb, user: root, password: (blank)
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectMySQL {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                if (conn != null && !conn.isClosed()) {
                    System.out.println("Connected to MySQL database 'testdb' successfully.");
                } else {
                    System.out.println("Failed to establish connection.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
