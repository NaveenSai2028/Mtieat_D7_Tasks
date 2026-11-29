import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductOperations dao = new ProductDAO();
        int choice;

        do {
            System.out.println("\n=== Product Inventory Management ===");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Display Low-Stock Products");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Category: ");
                    String category = scanner.nextLine();

                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();

                    System.out.print("Enter Stock Quantity: ");
                    int stock = scanner.nextInt();
                    scanner.nextLine();

                    dao.addProduct(new Product(id, name, category, price, stock));
                    break;

                case 2:
                    displayList(dao.viewProducts());
                    break;

                case 3:
                    System.out.print("Enter Product ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();
                    Product found = dao.searchProduct(searchId);
                    if (found != null) {
                        printProduct(found);
                    } else {
                        System.out.println("Product not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID to update: ");
                    int updId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Product Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter New Category: ");
                    String newCategory = scanner.nextLine();

                    System.out.print("Enter New Price: ");
                    double newPrice = scanner.nextDouble();

                    System.out.print("Enter New Stock Quantity: ");
                    int newStock = scanner.nextInt();
                    scanner.nextLine();

                    dao.updateProduct(new Product(updId, newName, newCategory, newPrice, newStock));
                    break;

                case 5:
                    System.out.print("Enter Product ID to delete: ");
                    int delId = scanner.nextInt();
                    scanner.nextLine();
                    dao.deleteProduct(delId);
                    break;

                case 6:
                    System.out.print("Enter Low-Stock Threshold (e.g., 10): ");
                    int threshold = scanner.nextInt();
                    scanner.nextLine();
                    displayList(dao.getLowStockProducts(threshold));
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void displayList(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products found.");
            return;
        }
        for (Product p : products) {
            printProduct(p);
        }
    }

    private static void printProduct(Product p) {
        System.out.println(
            "ID: " + p.getProductId() +
            " | Name: " + p.getProductName() +
            " | Category: " + p.getCategory() +
            " | Price: " + p.getPrice() +
            " | Stock: " + p.getStockQuantity()
        );
    }
}
