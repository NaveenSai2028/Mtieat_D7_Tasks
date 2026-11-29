import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderDAO dao = new OrderDAO();
        LinkedHashMap<Integer, Order> orderMap = dao.fetchAllOrders();
        LinkedList<Order> pendingOrders = new LinkedList<>();

        for (Order o : orderMap.values()) {
            if ("Pending".equalsIgnoreCase(o.getOrderStatus())) {
                pendingOrders.add(o);
            }
        }

        int choice;
        do {
            System.out.println("\n=== Online Order Management Using LinkedHashMap and LinkedList ===");
            System.out.println("1. Add New Order");
            System.out.println("2. Display All Orders (Insertion Order)");
            System.out.println("3. Display All Pending Orders");
            System.out.println("4. Process First Pending Order (removeFirst)");
            System.out.println("5. Delete Order");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Order ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String custName = scanner.nextLine();

                    System.out.print("Enter Product Name: ");
                    String prodName = scanner.nextLine();

                    System.out.print("Enter Total Amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    Order newOrder = new Order(id, custName, prodName, amount, "Pending");
                    if (dao.insertOrder(newOrder)) {
                        orderMap.put(id, newOrder);
                        pendingOrders.add(newOrder);
                        System.out.println("Order added to MySQL, LinkedHashMap, and Pending LinkedList!");
                    }
                    break;

                case 2:
                    if (orderMap.isEmpty()) {
                        System.out.println("No orders found.");
                    } else {
                        for (Map.Entry<Integer, Order> entry : orderMap.entrySet()) {
                            printOrder(entry.getValue());
                        }
                    }
                    break;

                case 3:
                    displayPendingOrders(pendingOrders);
                    break;

                case 4:
                    if (pendingOrders.isEmpty()) {
                        System.out.println("No pending orders to process.");
                    } else {
                        Order processed = pendingOrders.removeFirst();
                        if (dao.updateOrderStatus(processed.getOrderId(), "Processed")) {
                            processed.setOrderStatus("Processed");
                            orderMap.put(processed.getOrderId(), processed);
                            System.out.println("Processed Order ID: " + processed.getOrderId());
                            System.out.println("\n--- Remaining Pending Orders ---");
                            displayPendingOrders(pendingOrders);
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Order ID to delete: ");
                    int delId = scanner.nextInt();
                    scanner.nextLine();

                    if (dao.deleteOrder(delId)) {
                        orderMap.remove(delId);
                        Iterator<Order> it = pendingOrders.iterator();
                        while (it.hasNext()) {
                            if (it.next().getOrderId() == delId) {
                                it.remove();
                                break;
                            }
                        }
                        System.out.println("Order deleted successfully!");
                    } else {
                        System.out.println("Order ID not found.");
                    }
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

    private static void displayPendingOrders(LinkedList<Order> pending) {
        if (pending.isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }
        for (Order o : pending) {
            printOrder(o);
        }
    }

    private static void printOrder(Order o) {
        System.out.println(
            "Order ID: " + o.getOrderId() +
            " | Customer: " + o.getCustomerName() +
            " | Product: " + o.getProductName() +
            " | Amount: " + o.getTotalAmount() +
            " | Status: " + o.getOrderStatus()
        );
    }
}
