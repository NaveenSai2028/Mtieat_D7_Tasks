import java.sql.*;
import java.util.*;

public class Truck extends Vehicle {
    public Truck(int vehicleId, String vehicleName, double rentPerDay, String availability) {
        super(vehicleId, vehicleName, rentPerDay, availability);
    }

    @Override
    public String getVehicleType() {
        return "Truck";
    }

    @Override
    public double calculateRent(int days) {
        return (getRentPerDay() * days) + 500.0;
    }
}
