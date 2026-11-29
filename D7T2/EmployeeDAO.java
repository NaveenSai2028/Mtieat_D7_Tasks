import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {
    public void insertEmployee(Employee emp) {
        String sql = "INSERT INTO employees (employeeId, employeeName, designation, salary, department) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, emp.getEmployeeId());
            ps.setString(2, emp.getEmployeeName());
            ps.setString(3, emp.getDesignation());
            ps.setDouble(4, emp.getSalary());
            ps.setString(5, emp.getDepartment());

            if (ps.executeUpdate() > 0) {
                System.out.println("Employee inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public Employee searchEmployee(int employeeId) {
        String sql = "SELECT * FROM employees WHERE employeeId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, employeeId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                        rs.getInt("employeeId"),
                        rs.getString("employeeName"),
                        rs.getString("designation"),
                        rs.getDouble("salary"),
                        rs.getString("department")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return null;
    }

    public void updateSalary(int employeeId, double newSalary) {
        String sql = "UPDATE employees SET salary = ? WHERE employeeId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, newSalary);
            ps.setInt(2, employeeId);

            if (ps.executeUpdate() > 0) {
                System.out.println("Salary updated successfully!");
            } else {
                System.out.println("Employee ID not found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public void updateSalary(int employeeId, int percentageIncrement) {
        String sql = "UPDATE employees SET salary = salary + (salary * ? / 100.0) WHERE employeeId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, percentageIncrement);
            ps.setInt(2, employeeId);

            if (ps.executeUpdate() > 0) {
                System.out.println("Salary updated with " + percentageIncrement + "% increment!");
            } else {
                System.out.println("Employee ID not found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}