/* ResultSetMetaExample.java
 * Shows how to use ResultSetMetaData to inspect column names and types.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class ResultSetMetaExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                Statement st = conn.createStatement();
                st.executeUpdate("CREATE TABLE IF NOT EXISTS meta_table (id INT AUTO_INCREMENT PRIMARY KEY, col1 VARCHAR(50), col2 INT)");
                ResultSet rs = st.executeQuery("SELECT * FROM meta_table");
                ResultSetMetaData md = rs.getMetaData();
                int cols = md.getColumnCount();
                System.out.println("Column count: " + cols);
                for (int i = 1; i <= cols; i++) {
                    System.out.println(i + ": " + md.getColumnName(i) + " (Type: " + md.getColumnTypeName(i) + ")");
                }
                rs.close(); st.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
