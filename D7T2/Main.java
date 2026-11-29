import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Designation: ");
        String designation = scanner.nextLine();

        System.out.print("Enter Salary: ");
        double salary = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        Employee emp = new Employee(id, name, designation, salary, department);
        dao.insertEmployee(emp);

        System.out.print("\nEnter Employee ID to search: ");
        int searchId = scanner.nextInt();
        Employee found = dao.searchEmployee(searchId);
        displayEmployee(found);

        System.out.print("\nEnter Employee ID to update direct salary: ");
        int updId1 = scanner.nextInt();
        System.out.print("Enter New Salary: ");
        double newSalary = scanner.nextDouble();
        dao.updateSalary(updId1, newSalary);
        displayEmployee(dao.searchEmployee(updId1));

        System.out.print("\nEnter Employee ID to update salary by percentage: ");
        int updId2 = scanner.nextInt();
        System.out.print("Enter Percentage Increment: ");
        int percent = scanner.nextInt();
        dao.updateSalary(updId2, percent);
        displayEmployee(dao.searchEmployee(updId2));

        scanner.close();
    }

    private static void displayEmployee(Employee e) {
        if (e != null) {
            System.out.println(
                "ID: " + e.getEmployeeId() +
                " | Name: " + e.getEmployeeName() +
                " | Designation: " + e.getDesignation() +
                " | Salary: " + e.getSalary() +
                " | Department: " + e.getDepartment()
            );
        } else {
            System.out.println("Employee not found.");
        }
    }
}