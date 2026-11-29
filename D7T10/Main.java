import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleDAO dao = new VehicleDAO();
        int choice;

        do {
            System.out.println("\n=== Vehicle Rental Management ===");
            System.out.println("1. Insert Vehicle");
            System.out.println("2. Display Available Vehicles");
            System.out.println("3. Search Vehicle by ID");
            System.out.println("4. Rent Vehicle & Calculate Rent");
            System.out.println("5. Calculate Rental Charge Preview");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Vehicle ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Vehicle Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Vehicle Type (Car/Bike/Truck): ");
                    String type = scanner.nextLine();

                    System.out.print("Enter Rent Per Day: ");
                    double rent = scanner.nextDouble();
                    scanner.nextLine();

                    Vehicle vehicle;
                    if ("Car".equalsIgnoreCase(type)) {
                        vehicle = new Car(id, name, rent, "Available");
                    } else if ("Bike".equalsIgnoreCase(type)) {
                        vehicle = new Bike(id, name, rent, "Available");
                    } else {
                        vehicle = new Truck(id, name, rent, "Available");
                    }

                    dao.insertVehicle(vehicle);
                    break;

                case 2:
                    List<Vehicle> availableList = dao.getAvailableVehicles();
                    if (availableList.isEmpty()) {
                        System.out.println("No available vehicles found.");
                    } else {
                        for (Vehicle v : availableList) {
                            printVehicle(v);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Vehicle ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Vehicle found = dao.searchVehicleById(searchId);
                    if (found != null) {
                        printVehicle(found);
                    } else {
                        System.out.println("Vehicle not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Vehicle ID to rent: ");
                    int rentId = scanner.nextInt();

                    System.out.print("Enter Number of Days: ");
                    int rentDays = scanner.nextInt();
                    scanner.nextLine();

                    dao.rentVehicle(rentId, rentDays);
                    break;

                case 5:
                    System.out.print("Enter Vehicle ID: ");
                    int calcId = scanner.nextInt();

                    System.out.print("Enter Number of Days: ");
                    int calcDays = scanner.nextInt();
                    scanner.nextLine();

                    Vehicle calcVehicle = dao.searchVehicleById(calcId);
                    if (calcVehicle != null) {
                        System.out.println("Estimated Rent (" + calcVehicle.getVehicleType() + "): " + calcVehicle.calculateRent(calcDays));
                    } else {
                        System.out.println("Vehicle not found.");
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

    private static void printVehicle(Vehicle v) {
        System.out.println(
            "ID: " + v.getVehicleId() +
            " | Name: " + v.getVehicleName() +
            " | Type: " + v.getVehicleType() +
            " | Rent/Day: " + v.getRentPerDay() +
            " | Status: " + v.getAvailability()
        );
    }
}

