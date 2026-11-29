import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();
        ArrayList<Student> studentList = dao.fetchAllStudents();
        int choice;

        do {
            System.out.println("\n=== Student Management Using ArrayList ===");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Display Students by Department");
            System.out.println("5. Update Student Marks");
            System.out.println("6. Delete Student");
            System.out.println("7. Display Total Number of Students");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();

                    System.out.print("Enter Marks: ");
                    double marks = scanner.nextDouble();
                    scanner.nextLine();

                    Student newStudent = new Student(id, name, dept, age, marks);
                    if (dao.insertStudent(newStudent)) {
                        studentList.add(newStudent);
                        System.out.println("Student added to database and ArrayList!");
                    }
                    break;

                case 2:
                    if (studentList.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        for (Student s : studentList) {
                            printStudent(s);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    boolean found = false;
                    for (Student s : studentList) {
                        if (s.getStudentId() == searchId) {
                            printStudent(s);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Student not found in ArrayList.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Department Name: ");
                    String searchDept = scanner.nextLine();

                    boolean deptFound = false;
                    for (Student s : studentList) {
                        if (s.getDepartment().equalsIgnoreCase(searchDept)) {
                            printStudent(s);
                            deptFound = true;
                        }
                    }
                    if (!deptFound) {
                        System.out.println("No students found in department: " + searchDept);
                    }
                    break;

                case 5:
                    System.out.print("Enter Student ID to update marks: ");
                    int updId = scanner.nextInt();

                    System.out.print("Enter New Marks: ");
                    double newMarks = scanner.nextDouble();
                    scanner.nextLine();

                    if (dao.updateMarks(updId, newMarks)) {
                        for (Student s : studentList) {
                            if (s.getStudentId() == updId) {
                                s.setMarks(newMarks);
                                break;
                            }
                        }
                        System.out.println("Marks updated in MySQL and ArrayList!");
                    } else {
                        System.out.println("Student ID not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Student ID to delete: ");
                    int delId = scanner.nextInt();
                    scanner.nextLine();

                    if (dao.deleteStudent(delId)) {
                        Iterator<Student> iterator = studentList.iterator();
                        while (iterator.hasNext()) {
                            if (iterator.next().getStudentId() == delId) {
                                iterator.remove();
                                break;
                            }
                        }
                        System.out.println("Student deleted from MySQL and removed from ArrayList!");
                    } else {
                        System.out.println("Student ID not found.");
                    }
                    break;

                case 7:
                    System.out.println("Total Number of Students: " + studentList.size());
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

    private static void printStudent(Student s) {
        System.out.println(
            "ID: " + s.getStudentId() +
            " | Name: " + s.getStudentName() +
            " | Department: " + s.getDepartment() +
            " | Age: " + s.getAge() +
            " | Marks: " + s.getMarks()
        );
    }
}