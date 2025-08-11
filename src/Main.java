import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserManager userManager = new UserManager();

        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = userManager.login(username, password);

        if (user != null) {
            if (user.getRole().equals("admin")) {
                AdminManager adminManager = new AdminManager();
                adminMenu(scanner, adminManager);
            } else if (user.getRole().equals("customer")) {
                CustomerManager customerManager = new CustomerManager();
                customerMenu(scanner, customerManager);
            }
        } else {
            System.out.println("Invalid username or password.");
        }

        scanner.close();
    }

    private static void adminMenu(Scanner scanner, AdminManager adminManager) {
        while (true) {
            System.out.println("\nAdmin Menu:");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Remove Product");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    addProduct(scanner, adminManager);
                    break;
                case 2:
                    updateProduct(scanner, adminManager);
                    break;
                case 3:
                    removeProduct(scanner, adminManager);
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void addProduct(Scanner scanner, AdminManager adminManager) {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        System.out.print("Enter price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();  // Consume newline

        Product product = new Product(0, name, quantity, price);
        adminManager.addProductToInventory(product);
        System.out.println("Product added successfully.");
    }

    private static void updateProduct(Scanner scanner, AdminManager adminManager) {
        System.out.print("Enter product ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        System.out.print("Enter new product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter new quantity: ");
        int quantity = scanner.nextInt();
        System.out.print("Enter new price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();  // Consume newline

        Product product = new Product(id, name, quantity, price);
        adminManager.updateProductInInventory(product);
        System.out.println("Product updated successfully.");
    }

    private static void removeProduct(Scanner scanner, AdminManager adminManager) {
        System.out.print("Enter product ID to remove: ");
        int id = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        adminManager.removeProductFromInventory(id);
        System.out.println("Product removed successfully.");
    }

    private static void customerMenu(Scanner scanner, CustomerManager customerManager) {
        while (true) {
            System.out.println("\nCustomer Menu:");
            System.out.println("1. View Products");
            System.out.println("2. View Product Details");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    viewProducts(customerManager);
                    break;
                case 2:
                    viewProductDetails(scanner, customerManager);
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void viewProducts(CustomerManager customerManager) {
        LinkedList<Product> products = customerManager.viewProducts();
        System.out.println("Products:");
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            System.out.println("ID: " + product.getProductId() + ", Name: " + product.getProductName());
        }
    }

    private static void viewProductDetails(Scanner scanner, CustomerManager customerManager) {
        System.out.print("Enter product ID to view details: ");
        int id = scanner.nextInt();
        scanner.nextLine();  // Consume newline

        Product product = customerManager.viewProductDetails(id);
        if (product != null) {
            System.out.println("Product Details:");
            System.out.println("ID: " + product.getProductId());
            System.out.println("Name: " + product.getProductName());
            System.out.println("Quantity: " + product.getQuantity());
            System.out.println("Price: " + product.getPrice());
        } else {
            System.out.println("Product not found.");
        }
    }
}
