/* StatementDemo.java
 * Demonstrates Statement and PreparedStatement usage.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class StatementDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                Statement st = conn.createStatement();
                st.executeUpdate("CREATE TABLE IF NOT EXISTS students (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100), email VARCHAR(100))");
                st.executeUpdate("INSERT INTO students (name,email) VALUES ('Tom','tom@example.com')");
                st.executeUpdate("UPDATE students SET email='tom.new@example.com' WHERE name='Tom'"); 
                ResultSet rs = st.executeQuery("SELECT id,name,email FROM students");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + ": " + rs.getString("name") + " <" + rs.getString("email") + ">");
                }
                st.executeUpdate("DELETE FROM students WHERE name='Tom'"); 
                PreparedStatement ps = conn.prepareStatement("INSERT INTO students (name,email) VALUES (?,?)");
                ps.setString(1, "Alice"); ps.setString(2, "alice@example.com"); ps.executeUpdate();
                rs.close(); st.close(); ps.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
