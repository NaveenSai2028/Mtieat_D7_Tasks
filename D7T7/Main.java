import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderDAO dao = new OrderDAO();

        System.out.print("Enter Customer ID: ");
        int custId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Customer Name: ");
        String custName = scanner.nextLine();

        System.out.print("Enter Customer Email: ");
        String email = scanner.nextLine();

        Customer customer = new Customer(custId, custName, email);
        dao.insertCustomer(customer);

        System.out.print("\nEnter Product ID: ");
        int prodId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Product Name: ");
        String prodName = scanner.nextLine();

        System.out.print("Enter Product Price: ");
        double price = scanner.nextDouble();

        Product product = new Product(prodId, prodName, price);
        dao.insertProduct(product);

        System.out.print("\nEnter Order ID: ");
        int orderId = scanner.nextInt();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();

        Order order = new Order(orderId, customer, product, quantity);
        dao.insertOrder(order);

        System.out.println("\n--- All Order Details ---");
        dao.displayOrderDetails();

        scanner.close();
    }
}
