import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerManager {
    private Connection con;

    public CustomerManager() {
        DatabaseConnector db = new DatabaseConnector();
        db.getConnection();
        this.con = db.con;
    }

    public LinkedList<Product> viewProducts() {
        LinkedList<Product> products = new LinkedList<>();
        try {
            String query = "SELECT * FROM products";
            PreparedStatement stmt = con.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int productId = rs.getInt("product_id");
                String productName = rs.getString("product_name");
                int quantity = rs.getInt("quantity");
                double price = rs.getDouble("price");

                products.add(new Product(productId, productName, quantity, price));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    public Product viewProductDetails(int productId) {
        try {
            String query = "SELECT * FROM products WHERE product_id = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setInt(1, productId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String productName = rs.getString("product_name");
                int quantity = rs.getInt("quantity");
                double price = rs.getDouble("price");

                return new Product(productId, productName, quantity, price);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
