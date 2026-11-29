import java.sql.*;
import java.util.*;

public class ResultDAO implements ResultOperations {
    @Override
    public void insertMarks(StudentResult sr) {
        String sql = "INSERT INTO exam_results (resultId, studentId, studentName, subject, marks, result) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, sr.getResultId());
            ps.setInt(2, sr.getStudentId());
            ps.setString(3, sr.getStudentName());
            ps.setString(4, sr.getSubject());
            ps.setInt(5, sr.getMarks());
            ps.setString(6, sr.getResult());

            if (ps.executeUpdate() > 0) {
                System.out.println("Examination marks inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    @Override
    public List<StudentResult> getMarksByStudentId(int studentId) {
        List<StudentResult> list = new ArrayList<>();
        String sql = "SELECT * FROM exam_results WHERE studentId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new StudentResult(
                        rs.getInt("resultId"),
                        rs.getInt("studentId"),
                        rs.getString("studentName"),
                        rs.getString("subject"),
                        rs.getInt("marks"),
                        rs.getString("result")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void updateMarks(int resultId, int newMarks) {
        String newResult = (newMarks >= 40) ? "Pass" : "Fail";
        String sql = "UPDATE exam_results SET marks = ?, result = ? WHERE resultId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, newMarks);
            ps.setString(2, newResult);
            ps.setInt(3, resultId);

            if (ps.executeUpdate() > 0) {
                System.out.println("Marks updated successfully!");
            } else {
                System.out.println("Result ID not found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    @Override
    public List<StudentResult> getStudentsAbove80() {
        List<StudentResult> list = new ArrayList<>();
        String sql = "SELECT * FROM exam_results WHERE marks > 80";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new StudentResult(
                    rs.getInt("resultId"),
                    rs.getInt("studentId"),
                    rs.getString("studentName"),
                    rs.getString("subject"),
                    rs.getInt("marks"),
                    rs.getString("result")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    @Override
    public double getAverageMarks() {
        String sql = "SELECT AVG(marks) AS avg_marks FROM exam_results";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble("avg_marks");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return 0.0;
    }

    @Override
    public int getHighestMarks() {
        String sql = "SELECT MAX(marks) AS max_marks FROM exam_results";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("max_marks");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return 0;
    }
}