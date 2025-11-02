/* CRUDExample.java
 * Performs CRUD on 'employees' table.
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class CRUDExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                Statement st = conn.createStatement();
                st.executeUpdate("CREATE TABLE IF NOT EXISTS employees (id INT AUTO_INCREMENT PRIMARY KEY, fname VARCHAR(50), lname VARCHAR(50), email VARCHAR(100))");
                PreparedStatement ins = conn.prepareStatement("INSERT INTO employees (fname,lname,email) VALUES (?,?,?)");
                ins.setString(1, "John"); ins.setString(2, "Doe"); ins.setString(3, "john.doe@example.com"); ins.executeUpdate(); ins.close();
                PreparedStatement upd = conn.prepareStatement("UPDATE employees SET email=? WHERE fname=?"); upd.setString(1, "john.updated@example.com"); upd.setString(2, "John"); upd.executeUpdate(); upd.close();
                ResultSet rs = st.executeQuery("SELECT id,fname,lname,email FROM employees");
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + ": " + rs.getString("fname") + " " + rs.getString("lname") + " -> " + rs.getString("email"));
                }
                rs.close();
                PreparedStatement del = conn.prepareStatement("DELETE FROM employees WHERE fname=?"); del.setString(1, "John"); del.executeUpdate(); del.close();
                st.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
