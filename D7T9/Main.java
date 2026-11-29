import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ResultOperations dao = new ResultDAO();
        int choice;

        do {
            System.out.println("\n=== Student Examination Management ===");
            System.out.println("1. Insert Examination Marks");
            System.out.println("2. Retrieve Marks by Student ID");
            System.out.println("3. Update Examination Marks");
            System.out.println("4. Display Students Scored Above 80");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Highest Marks");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Result ID: ");
                    int resultId = scanner.nextInt();

                    System.out.print("Enter Student ID: ");
                    int studentId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = scanner.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = scanner.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = scanner.nextInt();
                    scanner.nextLine();

                    dao.insertMarks(new StudentResult(resultId, studentId, studentName, subject, marks));
                    break;

                case 2:
                    System.out.print("Enter Student ID to retrieve marks: ");
                    int searchStudentId = scanner.nextInt();
                    scanner.nextLine();

                    displayResults(dao.getMarksByStudentId(searchStudentId));
                    break;

                case 3:
                    System.out.print("Enter Result ID to update marks: ");
                    int updResultId = scanner.nextInt();

                    System.out.print("Enter New Marks: ");
                    int newMarks = scanner.nextInt();
                    scanner.nextLine();

                    dao.updateMarks(updResultId, newMarks);
                    break;

                case 4:
                    System.out.println("\n--- Students Scored Above 80 ---");
                    displayResults(dao.getStudentsAbove80());
                    break;

                case 5:
                    System.out.println("Average Marks: " + String.format("%.2f", dao.getAverageMarks()));
                    break;

                case 6:
                    System.out.println("Highest Marks: " + dao.getHighestMarks());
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

    private static void displayResults(List<StudentResult> list) {
        if (list.isEmpty()) {
            System.out.println("No exam results found.");
            return;
        }
        for (StudentResult sr : list) {
            System.out.println(
                "Result ID: " + sr.getResultId() +
                " | Student ID: " + sr.getStudentId() +
                " | Name: " + sr.getStudentName() +
                " | Subject: " + sr.getSubject() +
                " | Marks: " + sr.getMarks() +
                " | Result: " + sr.getResult()
            );
        }
    }
}
