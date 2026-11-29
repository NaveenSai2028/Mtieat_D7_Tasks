import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();
        HashMap<Integer, Employee> employeeMap = dao.fetchAllEmployees();
        int choice;

        do {
            System.out.println("\n=== Employee Department Management Using HashMap ===");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees (entrySet)");
            System.out.println("3. Search Employee by ID (get)");
            System.out.println("4. Check Employee ID Exists (containsKey)");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Remove Employee (remove)");
            System.out.println("7. Display Employees by Department");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Employee Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = scanner.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = scanner.nextDouble();
                    scanner.nextLine();

                    Employee newEmp = new Employee(id, name, dept, salary);
                    if (dao.insertEmployee(newEmp)) {
                        employeeMap.put(id, newEmp);
                        System.out.println("Employee inserted into MySQL and HashMap!");
                    }
                    break;

                case 2:
                    if (employeeMap.isEmpty()) {
                        System.out.println("No employee records found.");
                    } else {
                        for (Map.Entry<Integer, Employee> entry : employeeMap.entrySet()) {
                            System.out.print("Key [" + entry.getKey() + "] -> ");
                            printEmployee(entry.getValue());
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Employee found = employeeMap.get(searchId);
                    if (found != null) {
                        printEmployee(found);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID to check: ");
                    int checkId = scanner.nextInt();
                    scanner.nextLine();

                    if (employeeMap.containsKey(checkId)) {
                        System.out.println("Employee ID " + checkId + " exists in HashMap.");
                    } else {
                        System.out.println("Employee ID " + checkId + " does not exist.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Employee ID to update salary: ");
                    int updId = scanner.nextInt();

                    System.out.print("Enter New Salary: ");
                    double newSalary = scanner.nextDouble();
                    scanner.nextLine();

                    if (employeeMap.containsKey(updId) && dao.updateSalary(updId, newSalary)) {
                        Employee emp = employeeMap.get(updId);
                        emp.setSalary(newSalary);
                        employeeMap.put(updId, emp);
                        System.out.println("Salary updated in MySQL and HashMap!");
                    } else {
                        System.out.println("Employee ID not found.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Employee ID to remove: ");
                    int remId = scanner.nextInt();
                    scanner.nextLine();

                    if (employeeMap.containsKey(remId)) {
                        dao.deleteEmployee(remId);
                        Employee removed = employeeMap.remove(remId);
                        System.out.println("Removed Employee: " + removed.getEmployeeName());
                    } else {
                        System.out.println("Employee ID not found.");
                    }
                    break;

                case 7:
                    System.out.print("Enter Department Name: ");
                    String searchDept = scanner.nextLine();

                    boolean deptFound = false;
                    for (Employee e : employeeMap.values()) {
                        if (e.getDepartment().equalsIgnoreCase(searchDept)) {
                            printEmployee(e);
                            deptFound = true;
                        }
                    }
                    if (!deptFound) {
                        System.out.println("No employees found in department: " + searchDept);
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

    private static void printEmployee(Employee e) {
        System.out.println(
            "ID: " + e.getEmployeeId() +
            " | Name: " + e.getEmployeeName() +
            " | Department: " + e.getDepartment() +
            " | Salary: " + e.getSalary()
        );
    }
}
