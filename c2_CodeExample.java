/* DriverInfo.java
 * Prints registered JDBC drivers and attempts to load MySQL driver.
 */
import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

public class DriverInfo {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found. Add connector to classpath.");
        }
        Enumeration<Driver> drivers = DriverManager.getDrivers();
        while (drivers.hasMoreElements()) {
            Driver d = drivers.nextElement();
            System.out.println("Driver: " + d.getClass().getName());
        }
    }
}
