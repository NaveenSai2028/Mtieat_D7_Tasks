import java.sql.*;
import java.util.*;

public class EmployeeDAO {
    public HashMap<Integer, Employee> fetchAllEmployees() {
        HashMap<Integer, Employee> map = new HashMap<>();
        String sql = "SELECT * FROM employees";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("employee_id");
                Employee emp = new Employee(
                    id,
                    rs.getString("employee_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );
                map.put(id, emp);
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return map;
    }

    public boolean insertEmployee(Employee emp) {
        String sql = "INSERT INTO employees (employee_id, employee_name, department, salary) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, emp.getEmployeeId());
            ps.setString(2, emp.getEmployeeName());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }

    public boolean updateSalary(int employeeId, double newSalary) {
        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteEmployee(int employeeId) {
        String sql = "DELETE FROM employees WHERE employee_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, employeeId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }
}