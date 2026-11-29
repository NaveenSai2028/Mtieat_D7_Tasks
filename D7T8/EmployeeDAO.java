import java.sql.*;
import java.util.*;

public class EmployeeDAO {
    public void insertDepartment(Department dept) {
        String sql = "INSERT INTO departments (departmentId, departmentName) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, dept.getDepartmentId());
            ps.setString(2, dept.getDepartmentName());

            if (ps.executeUpdate() > 0) {
                System.out.println("Department inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public void insertEmployee(Employee emp) {
        String sql = "INSERT INTO employees (employeeId, employeeName, role, salary, departmentId) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, emp.getEmployeeId());
            ps.setString(2, emp.getEmployeeName());
            ps.setString(3, emp.getRole());
            ps.setDouble(4, emp.getSalary());
            ps.setInt(5, emp.getDepartmentId());

            if (ps.executeUpdate() > 0) {
                System.out.println("Employee inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public List<Employee> getEmployeesByDepartment(int departmentId) {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees WHERE departmentId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, departmentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapEmployee(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    public Employee searchEmployeeById(int employeeId) {
        String sql = "SELECT * FROM employees WHERE employeeId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, employeeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapEmployee(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return null;
    }

    public void displayEmployeesWithDepartment() {
        String sql = "SELECT e.employeeId, e.employeeName, e.role, e.salary, d.departmentName " +
                     "FROM employees e " +
                     "INNER JOIN departments d ON e.departmentId = d.departmentId";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    "ID: " + rs.getInt("employeeId") +
                    " | Name: " + rs.getString("employeeName") +
                    " | Role: " + rs.getString("role") +
                    " | Salary: " + rs.getDouble("salary") +
                    " | Department: " + rs.getString("departmentName")
                );
            }
            if (!found) {
                System.out.println("No employee records found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    private Employee mapEmployee(ResultSet rs) throws SQLException {
        int id = rs.getInt("employeeId");
        String name = rs.getString("employeeName");
        String role = rs.getString("role");
        double salary = rs.getDouble("salary");
        int deptId = rs.getInt("departmentId");

        if ("Developer".equalsIgnoreCase(role)) {
            return new Developer(id, name, salary, deptId);
        } else if ("Tester".equalsIgnoreCase(role)) {
            return new Tester(id, name, salary, deptId);
        } else if ("Manager".equalsIgnoreCase(role)) {
            return new Manager(id, name, salary, deptId);
        } else {
            return new Employee(id, name, salary, deptId);
        }
    }
}