import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
    public Connection con;

    public void getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/InventoryDB";
            String username = "root";  // Replace with your database username
            String password = "";       // Replace with your database password

            con = DriverManager.getConnection(url, username, password);

            if (con == null) {
                System.out.println("Failed to make connection!");
            } else {
                System.out.println("Connected to database.");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }
}
