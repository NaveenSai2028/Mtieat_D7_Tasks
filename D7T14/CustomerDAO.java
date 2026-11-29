import java.sql.*;
import java.util.*;

public class CustomerDAO {
    public TreeMap<Integer, Customer> fetchAllCustomers() {
        TreeMap<Integer, Customer> map = new TreeMap<>();
        String sql = "SELECT * FROM customers";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("customer_id");
                Customer c = new Customer(
                    id,
                    rs.getString("customer_name"),
                    rs.getString("phone_number"),
                    rs.getString("city")
                );
                map.put(id, c);
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return map;
    }

    public boolean insertCustomer(Customer c) {
        String sql = "INSERT INTO customers (customer_id, customer_name, phone_number, city) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getCustomerId());
            ps.setString(2, c.getCustomerName());
            ps.setString(3, c.getPhoneNumber());
            ps.setString(4, c.getCity());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }

    public boolean updatePhoneNumber(int customerId, String newPhone) {
        String sql = "UPDATE customers SET phone_number = ? WHERE customer_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newPhone);
            ps.setInt(2, customerId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }
}