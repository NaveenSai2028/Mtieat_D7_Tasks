import java.sql.*;
import java.util.*;

public class OrderDAO {
    public void insertCustomer(Customer customer) {
        String sql = "INSERT INTO customers (customerId, customerName, email) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, customer.getCustomerId());
            ps.setString(2, customer.getCustomerName());
            ps.setString(3, customer.getEmail());

            if (ps.executeUpdate() > 0) {
                System.out.println("Customer inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public void insertProduct(Product product) {
        String sql = "INSERT INTO products (productId, productName, price) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, product.getProductId());
            ps.setString(2, product.getProductName());
            ps.setDouble(3, product.getPrice());

            if (ps.executeUpdate() > 0) {
                System.out.println("Product inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public void insertOrder(Order order) {
        String sql = "INSERT INTO orders (orderId, customerId, productId, quantity, totalAmount) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, order.getOrderId());
            ps.setInt(2, order.getCustomer().getCustomerId());
            ps.setInt(3, order.getProduct().getProductId());
            ps.setInt(4, order.getQuantity());
            ps.setDouble(5, order.getTotalAmount());

            if (ps.executeUpdate() > 0) {
                System.out.println("Order placed successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public void displayOrderDetails() {
        String sql = "SELECT o.orderId, c.customerName, p.productName, o.quantity, o.totalAmount " +
                     "FROM orders o " +
                     "INNER JOIN customers c ON o.customerId = c.customerId " +
                     "INNER JOIN products p ON o.productId = p.productId";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    "Order ID: " + rs.getInt("orderId") +
                    " | Customer: " + rs.getString("customerName") +
                    " | Product: " + rs.getString("productName") +
                    " | Quantity: " + rs.getInt("quantity") +
                    " | Total Amount: " + rs.getDouble("totalAmount")
                );
            }
            if (!found) {
                System.out.println("No orders found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}