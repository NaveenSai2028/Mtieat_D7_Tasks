import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AttendanceDAO dao = new AttendanceDAO();
        int choice;

        do {
            System.out.println("\n=== Student Attendance Management ===");
            System.out.println("1. Insert Attendance Details");
            System.out.println("2. Display All Attendance Records");
            System.out.println("3. Search Attendance by Student ID");
            System.out.println("4. Update Attendance After New Class");
            System.out.println("5. Display Students Below 75%");
            System.out.println("6. Display Students Above 90%");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Attendance ID: ");
                    int attId = scanner.nextInt();

                    System.out.print("Enter Student ID: ");
                    int studId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studName = scanner.nextLine();

                    System.out.print("Enter Total Classes: ");
                    int total = scanner.nextInt();

                    System.out.print("Enter Attended Classes: ");
                    int attended = scanner.nextInt();
                    scanner.nextLine();

                    dao.insertAttendance(new Attendance(attId, studId, studName, total, attended));
                    break;

                case 2:
                    displayList(dao.getAllAttendance());
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Attendance found = dao.searchByStudentId(searchId);
                    if (found != null) {
                        printRecord(found);
                    } else {
                        System.out.println("Attendance record not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int updId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Was student present? (yes/no): ");
                    String status = scanner.nextLine();
                    boolean isPresent = "yes".equalsIgnoreCase(status) || "y".equalsIgnoreCase(status);

                    dao.updateAfterNewClass(updId, isPresent);
                    break;

                case 5:
                    System.out.println("\n--- Students with Attendance Below 75% ---");
                    displayList(dao.getAttendanceBelow75());
                    break;

                case 6:
                    System.out.println("\n--- Students with Attendance Above 90% ---");
                    displayList(dao.getAttendanceAbove90());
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

    private static void displayList(List<Attendance> list) {
        if (list.isEmpty()) {
            System.out.println("No attendance records found.");
            return;
        }
        for (Attendance a : list) {
            printRecord(a);
        }
    }

    private static void printRecord(Attendance a) {
        System.out.println(
            "Attendance ID: " + a.getAttendanceId() +
            " | Student ID: " + a.getStudentId() +
            " | Name: " + a.getStudentName() +
            " | Total: " + a.getTotalClasses() +
            " | Attended: " + a.getAttendedClasses() +
            " | Percentage: " + String.format("%.2f", a.getAttendancePercentage()) + "%"
        );
    }
}
