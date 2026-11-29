import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CustomerDAO dao = new CustomerDAO();
        TreeMap<Integer, Customer> customerMap = dao.fetchAllCustomers();
        int choice;

        do {
            System.out.println("\n=== Customer Contact Directory Using TreeMap ===");
            System.out.println("1. Add Customer");
            System.out.println("2. Display Customers in Ascending Order (entrySet)");
            System.out.println("3. Search Customer by ID");
            System.out.println("4. Display First and Last Customer (firstKey / lastKey)");
            System.out.println("5. Update Customer Phone Number");
            System.out.println("6. Display Total Number of Customers");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = scanner.nextLine();

                    System.out.print("Enter City: ");
                    String city = scanner.nextLine();

                    Customer newCust = new Customer(id, name, phone, city);
                    if (dao.insertCustomer(newCust)) {
                        customerMap.put(id, newCust);
                        System.out.println("Customer inserted into MySQL and TreeMap!");
                    }
                    break;

                case 2:
                    if (customerMap.isEmpty()) {
                        System.out.println("No customers found.");
                    } else {
                        for (Map.Entry<Integer, Customer> entry : customerMap.entrySet()) {
                            System.out.print("Key [" + entry.getKey() + "] -> ");
                            printCustomer(entry.getValue());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Customer ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Customer found = customerMap.get(searchId);
                    if (found != null) {
                        printCustomer(found);
                    } else {
                        System.out.println("Customer not found.");
                    }
                    break;

                case 4:
                    if (customerMap.isEmpty()) {
                        System.out.println("Directory is empty.");
                    } else {
                        int firstId = customerMap.firstKey();
                        int lastId = customerMap.lastKey();
                        System.out.print("First Customer: ");
                        printCustomer(customerMap.get(firstId));
                        System.out.print("Last Customer: ");
                        printCustomer(customerMap.get(lastId));
                    }
                    break;

                case 5:
                    System.out.print("Enter Customer ID to update phone: ");
                    int updId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Phone Number: ");
                    String newPhone = scanner.nextLine();

                    if (customerMap.containsKey(updId) && dao.updatePhoneNumber(updId, newPhone)) {
                        Customer c = customerMap.get(updId);
                        c.setPhoneNumber(newPhone);
                        customerMap.put(updId, c);
                        System.out.println("Phone number updated in MySQL and TreeMap!");
                    } else {
                        System.out.println("Customer ID not found.");
                    }
                    break;

                case 6:
                    System.out.println("Total Number of Customers: " + customerMap.size());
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

    private static void printCustomer(Customer c) {
        System.out.println(
            "ID: " + c.getCustomerId() +
            " | Name: " + c.getCustomerName() +
            " | Phone: " + c.getPhoneNumber() +
            " | City: " + c.getCity()
        );
    }
}