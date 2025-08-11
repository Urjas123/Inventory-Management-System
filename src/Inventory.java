public class Inventory {
    private LinkedList<Product> products;

    public Inventory() {
        products = new LinkedList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public boolean removeProduct(int productId) {
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            if (product.getProductId() == productId) {
                return products.remove(product);
            }
        }
        return false;
    }

    public Product getProduct(int productId) {
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            if (product.getProductId() == productId) {
                return product;
            }
        }
        return null;
    }

    public LinkedList<Product> getAllProducts() {
        return products;
    }
}
