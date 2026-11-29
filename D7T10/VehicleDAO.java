import java.sql.*;
import java.util.*;

public class VehicleDAO {
    public void insertVehicle(Vehicle vehicle) {
        String sql = "INSERT INTO vehicles (vehicleId, vehicleName, vehicleType, rentPerDay, availability) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, vehicle.getVehicleId());
            ps.setString(2, vehicle.getVehicleName());
            ps.setString(3, vehicle.getVehicleType());
            ps.setDouble(4, vehicle.getRentPerDay());
            ps.setString(5, vehicle.getAvailability());

            if (ps.executeUpdate() > 0) {
                System.out.println("Vehicle added successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public List<Vehicle> getAvailableVehicles() {
        List<Vehicle> list = new ArrayList<>();
        String sql = "SELECT * FROM vehicles WHERE availability = 'Available'";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapVehicle(rs));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    public Vehicle searchVehicleById(int vehicleId) {
        String sql = "SELECT * FROM vehicles WHERE vehicleId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, vehicleId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapVehicle(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return null;
    }

    public void rentVehicle(int vehicleId, int days) {
        Vehicle v = searchVehicleById(vehicleId);
        if (v != null && "Available".equalsIgnoreCase(v.getAvailability())) {
            String sql = "UPDATE vehicles SET availability = 'Rented' WHERE vehicleId = ?";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, vehicleId);
                if (ps.executeUpdate() > 0) {
                    System.out.println("Vehicle rented successfully!");
                    System.out.println("Total Rental Charge for " + days + " day(s): " + v.calculateRent(days));
                }
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        } else {
            System.out.println("Vehicle is not available or invalid Vehicle ID.");
        }
    }

    private Vehicle mapVehicle(ResultSet rs) throws SQLException {
        int id = rs.getInt("vehicleId");
        String name = rs.getString("vehicleName");
        String type = rs.getString("vehicleType");
        double rent = rs.getDouble("rentPerDay");
        String avail = rs.getString("availability");

        if ("Car".equalsIgnoreCase(type)) {
            return new Car(id, name, rent, avail);
        } else if ("Bike".equalsIgnoreCase(type)) {
            return new Bike(id, name, rent, avail);
        } else {
            return new Truck(id, name, rent, avail);
        }
    }
}