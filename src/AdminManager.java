import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AdminManager {
    private Connection con;

    public AdminManager() {
        DatabaseConnector db = new DatabaseConnector();
        db.getConnection();
        this.con = db.con;
    }

    public void addProductToInventory(Product product) {
        try {
            String query = "INSERT INTO products (product_name, quantity, price) VALUES (?, ?, ?)";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, product.getProductName());
            stmt.setInt(2, product.getQuantity());
            stmt.setDouble(3, product.getPrice());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void removeProductFromInventory(int productId) {
        try {
            String query = "DELETE FROM products WHERE product_id = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setInt(1, productId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void updateProductInInventory(Product product) {
        try {
            String query = "UPDATE products SET product_name = ?, quantity = ?, price = ? WHERE product_id = ?";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setString(1, product.getProductName());
            stmt.setInt(2, product.getQuantity());
            stmt.setDouble(3, product.getPrice());
            stmt.setInt(4, product.getProductId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
