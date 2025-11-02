/* ResultSetDemo.java
 * Demonstrates processing and navigation of ResultSet.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ResultSetDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                Statement st = conn.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
                st.executeUpdate("CREATE TABLE IF NOT EXISTS sample (id INT AUTO_INCREMENT PRIMARY KEY, info VARCHAR(100))");
                st.executeUpdate("INSERT INTO sample (info) VALUES ('A'), ('B'), ('C')");
                ResultSet rs = st.executeQuery("SELECT id,info FROM sample ORDER BY id");
                while (rs.next()) {
                    System.out.println("Row: " + rs.getInt("id") + " -> " + rs.getString("info"));
                }
                if (rs.last()) {
                    System.out.println("Last row: " + rs.getInt("id") + " -> " + rs.getString("info"));
                }
                if (rs.first()) {
                    System.out.println("First row: " + rs.getInt("id") + " -> " + rs.getString("info"));
                }
                rs.close(); st.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
