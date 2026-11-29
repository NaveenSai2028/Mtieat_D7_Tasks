import java.sql.*;
import java.util.*;

public class AttendanceDAO {
    public void insertAttendance(Attendance a) {
        String sql = "INSERT INTO attendance (attendance_id, student_id, student_name, total_classes, attended_classes, attendance_percentage) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, a.getAttendanceId());
            ps.setInt(2, a.getStudentId());
            ps.setString(3, a.getStudentName());
            ps.setInt(4, a.getTotalClasses());
            ps.setInt(5, a.getAttendedClasses());
            ps.setDouble(6, a.getAttendancePercentage());

            if (ps.executeUpdate() > 0) {
                System.out.println("Attendance record inserted successfully! Percentage: " + String.format("%.2f", a.getAttendancePercentage()) + "%");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public List<Attendance> getAllAttendance() {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapAttendance(rs));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    public Attendance searchByStudentId(int studentId) {
        String sql = "SELECT * FROM attendance WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapAttendance(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return null;
    }

    public void updateAfterNewClass(int studentId, boolean isPresent) {
        Attendance current = searchByStudentId(studentId);
        if (current != null) {
            int newTotal = current.getTotalClasses() + 1;
            int newAttended = isPresent ? current.getAttendedClasses() + 1 : current.getAttendedClasses();
            double newPercentage = Attendance.calculatePercentage(newTotal, newAttended);

            String sql = "UPDATE attendance SET total_classes = ?, attended_classes = ?, attendance_percentage = ? WHERE student_id = ?";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, newTotal);
                ps.setInt(2, newAttended);
                ps.setDouble(3, newPercentage);
                ps.setInt(4, studentId);

                if (ps.executeUpdate() > 0) {
                    System.out.println("Attendance updated! New Percentage: " + String.format("%.2f", newPercentage) + "%");
                }
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        } else {
            System.out.println("Student ID not found.");
        }
    }

    public List<Attendance> getAttendanceBelow75() {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE attendance_percentage < 75.0";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapAttendance(rs));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    public List<Attendance> getAttendanceAbove90() {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance WHERE attendance_percentage > 90.0";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapAttendance(rs));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    private Attendance mapAttendance(ResultSet rs) throws SQLException {
        return new Attendance(
            rs.getInt("attendance_id"),
            rs.getInt("student_id"),
            rs.getString("student_name"),
            rs.getInt("total_classes"),
            rs.getInt("attended_classes"),
            rs.getDouble("attendance_percentage")
        );
    }
}