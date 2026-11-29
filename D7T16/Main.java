import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserDAO dao = new UserDAO();
        int choice;

        do {
            System.out.println("\n=== Login Authentication System ===");
            System.out.println("1. Register User");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter User ID: ");
                    int userId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String password = scanner.nextLine();

                    System.out.print("Enter Email: ");
                    String email = scanner.nextLine();

                    User newUser = new User(userId, username, password, email);
                    if (dao.registerUser(newUser)) {
                        System.out.println("User registered successfully!");
                    } else {
                        System.out.println("Registration failed.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Username: ");
                    String loginUser = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String loginPass = scanner.nextLine();

                    if (dao.validateLogin(loginUser, loginPass)) {
                        System.out.println("Login successful! Welcome, " + loginUser + ".");
                    } else {
                        System.out.println("Invalid credentials. Please try again.");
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
}