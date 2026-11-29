import java.sql.*;
import java.util.*;

public class Manager extends Employee {
    public Manager(int employeeId, String employeeName, double salary, int departmentId) {
        super(employeeId, employeeName, salary, departmentId);
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.25;
    }
}