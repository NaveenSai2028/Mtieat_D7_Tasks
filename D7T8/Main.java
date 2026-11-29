import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        int choice;

        do {
            System.out.println("\n=== Employee Department Management ===");
            System.out.println("1. Add Department");
            System.out.println("2. Insert Employee");
            System.out.println("3. Display Employees Department-Wise");
            System.out.println("4. Search Employee by ID");
            System.out.println("5. Display Employee Names with Department Names (JOIN)");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Department ID: ");
                    int deptId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Department Name: ");
                    String deptName = scanner.nextLine();

                    dao.insertDepartment(new Department(deptId, deptName));
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int empId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String empName = scanner.nextLine();

                    System.out.print("Enter Role (Developer/Tester/Manager): ");
                    String role = scanner.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = scanner.nextDouble();

                    System.out.print("Enter Department ID: ");
                    int empDeptId = scanner.nextInt();
                    scanner.nextLine();

                    Employee emp;
                    if ("Developer".equalsIgnoreCase(role)) {
                        emp = new Developer(empId, empName, salary, empDeptId);
                    } else if ("Tester".equalsIgnoreCase(role)) {
                        emp = new Tester(empId, empName, salary, empDeptId);
                    } else if ("Manager".equalsIgnoreCase(role)) {
                        emp = new Manager(empId, empName, salary, empDeptId);
                    } else {
                        emp = new Employee(empId, empName, salary, empDeptId);
                    }

                    dao.insertEmployee(emp);
                    break;

                case 3:
                    System.out.print("Enter Department ID: ");
                    int searchDeptId = scanner.nextInt();
                    scanner.nextLine();

                    List<Employee> deptEmployees = dao.getEmployeesByDepartment(searchDeptId);
                    if (deptEmployees.isEmpty()) {
                        System.out.println("No employees found in this department.");
                    } else {
                        for (Employee e : deptEmployees) {
                            printEmployee(e);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Employee found = dao.searchEmployeeById(searchId);
                    if (found != null) {
                        printEmployee(found);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 5:
                    dao.displayEmployeesWithDepartment();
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

    private static void printEmployee(Employee e) {
        System.out.println(
            "ID: " + e.getEmployeeId() +
            " | Name: " + e.getEmployeeName() +
            " | Role: " + e.getRole() +
            " | Salary: " + e.getSalary() +
            " | Calculated Bonus: " + e.calculateBonus()
        );
    }
}