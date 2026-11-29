import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void insertStudent(Student student) {
        String sql = "INSERT INTO students (studentId, studentName, age, department, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getStudentName());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getDepartment());
            ps.setString(5, student.getEmail());

            if (ps.executeUpdate() > 0) {
                System.out.println("Student inserted successfully: " + student.getStudentName());
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Student s = new Student(
                    rs.getInt("studentId"),
                    rs.getString("studentName"),
                    rs.getInt("age"),
                    rs.getString("department"),
                    rs.getString("email")
                );
                students.add(s);
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return students;
    }
}