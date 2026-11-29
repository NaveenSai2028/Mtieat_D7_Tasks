import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CustomerDAO dao = new CustomerDAO();

        System.out.print("Enter Customer ID to search: ");
        int customerId = scanner.nextInt();
        scanner.nextLine();

        Customer existing = dao.searchCustomerById(customerId);
        if (existing != null) {
            System.out.println("\n--- Existing Customer Details ---");
            System.out.println("Customer ID: " + existing.getCustomerId());
            System.out.println("Name: " + existing.getCustomerName());
            System.out.println("Existing Email: " + existing.getEmail());
            System.out.println("Existing Phone Number: " + existing.getPhoneNumber());

            System.out.print("\nEnter New Email: ");
            String newEmail = scanner.nextLine();

            System.out.print("Enter New Phone Number: ");
            String newPhone = scanner.nextLine();

            if (dao.updateCustomerContact(customerId, newEmail, newPhone)) {
                System.out.println("\nCustomer details updated successfully!");
                Customer updated = dao.searchCustomerById(customerId);
                System.out.println("\n--- Updated Customer Details ---");
                System.out.println("Customer ID: " + updated.getCustomerId());
                System.out.println("Name: " + updated.getCustomerName());
                System.out.println("Updated Email: " + updated.getEmail());
                System.out.println("Updated Phone Number: " + updated.getPhoneNumber());
            } else {
                System.out.println("Failed to update customer details.");
            }
        } else {
            System.out.println("Customer ID not found.");
        }

        scanner.close();
    }
}