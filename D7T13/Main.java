import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();
        List<Product> products = dao.fetchAllProducts();
        HashSet<String> categories = new HashSet<>();

        for (Product p : products) {
            categories.add(p.getCategory());
        }

        int choice;
        do {
            System.out.println("\n=== Unique Product Category Management Using HashSet ===");
            System.out.println("1. Insert Product & Update Categories");
            System.out.println("2. Display All Unique Categories");
            System.out.println("3. Search Category (contains)");
            System.out.println("4. Add New Category to HashSet");
            System.out.println("5. Remove Category from HashSet (remove)");
            System.out.println("6. Display Total Unique Categories (size)");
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
                    String cat = scanner.nextLine();

                    System.out.print("Enter Price: ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();

                    Product newProduct = new Product(id, name, cat, price);
                    if (dao.insertProduct(newProduct)) {
                        categories.add(cat);
                        System.out.println("Product inserted into MySQL and category synced!");
                    }
                    break;

                case 2:
                    if (categories.isEmpty()) {
                        System.out.println("No categories available.");
                    } else {
                        System.out.println("Unique Categories:");
                        for (String c : categories) {
                            System.out.println("- " + c);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Category Name to search: ");
                    String searchCat = scanner.nextLine();
                    if (categories.contains(searchCat)) {
                        System.out.println("Category '" + searchCat + "' exists.");
                    } else {
                        System.out.println("Category '" + searchCat + "' does not exist.");
                    }
                    break;

                case 4:
                    System.out.print("Enter New Category Name: ");
                    String newCat = scanner.nextLine();
                    if (categories.add(newCat)) {
                        System.out.println("Category '" + newCat + "' added.");
                    } else {
                        System.out.println("Category '" + newCat + "' already exists (duplicate ignored).");
                    }
                    break;

                case 5:
                    System.out.print("Enter Category Name to remove: ");
                    String remCat = scanner.nextLine();
                    if (categories.remove(remCat)) {
                        System.out.println("Category '" + remCat + "' removed from HashSet.");
                    } else {
                        System.out.println("Category '" + remCat + "' not found.");
                    }
                    break;

                case 6:
                    System.out.println("Total Number of Unique Categories: " + categories.size());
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
}
