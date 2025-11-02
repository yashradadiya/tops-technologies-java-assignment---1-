/* QueryExamples.java
 * Demonstrates basic SQL queries executed from Java.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class QueryExamples {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                Statement st = conn.createStatement();
                st.executeUpdate("CREATE TABLE IF NOT EXISTS demo (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100), value INT)");
                st.executeUpdate("INSERT INTO demo (name,value) VALUES ('A',10),('B',20)");
                st.executeUpdate("UPDATE demo SET value=15 WHERE name='A'");
                ResultSet rs = st.executeQuery("SELECT id,name,value FROM demo WHERE value>=15");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + ": " + rs.getString("name") + " -> " + rs.getInt("value"));
                }
                st.executeUpdate("DELETE FROM demo WHERE name='B'");
                rs.close(); st.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
