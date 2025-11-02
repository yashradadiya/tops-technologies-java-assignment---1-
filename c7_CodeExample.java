/* MetaDataExample.java
 * Retrieves and displays database metadata information.
 */
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class MetaDataExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "root";
        String pass = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(url, user, pass)) {
                DatabaseMetaData meta = conn.getMetaData();
                System.out.println("Database Product: " + meta.getDatabaseProductName());
                System.out.println("Database Version: " + meta.getDatabaseProductVersion());
                ResultSet tables = meta.getTables(null, null, "%", new String[] {"TABLE"});
                System.out.println("Tables:");
                while (tables.next()) {
                    System.out.println(" - " + tables.getString("TABLE_NAME"));
                }
                tables.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
