/* CallableExample.java
 * Demonstrates how to call a stored procedure with IN and OUT parameters.
 * Ensure the stored procedure `getFullName` exists as described in comments before running.
 */
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class CallableExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                CallableStatement cs = conn.prepareCall("{call getFullName(?,?)}");
                cs.setInt(1, 1);
                cs.registerOutParameter(2, java.sql.Types.VARCHAR);
                cs.execute();
                String name = cs.getString(2);
                System.out.println("Full name from procedure: " + name);
                cs.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
