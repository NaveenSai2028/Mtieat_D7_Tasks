package dao;

import model.Student;
import model.StudentMarks;
import util.DBConnection;
import java.sql.*;
import java.util.*;

public class StudentDAO {
    public ArrayList<Student> fetchAllStudents() {
        ArrayList<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getString("department"),
                    rs.getInt("age")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    public ArrayList<StudentMarks> fetchAllMarks() {
        ArrayList<StudentMarks> list = new ArrayList<>();
        String sql = "SELECT * FROM marks";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new StudentMarks(
                    rs.getInt("mark_id"),
                    rs.getInt("student_id"),
                    rs.getString("subject"),
                    rs.getInt("marks")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    public boolean insertStudent(Student s) {
        String sql = "INSERT INTO students (student_id, student_name, department, age) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getStudentName());
            ps.setString(3, s.getDepartment());
            ps.setInt(4, s.getAge());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }

    public boolean insertMarks(StudentMarks sm) {
        String sql = "INSERT INTO marks (mark_id, student_id, subject, marks) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, sm.getMarkId());
            ps.setInt(2, sm.getStudentId());
            ps.setString(3, sm.getSubject());
            ps.setInt(4, sm.getMarks());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }

    public boolean updateMarks(int markId, int newMarks) {
        String sql = "UPDATE marks SET marks = ? WHERE mark_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, newMarks);
            ps.setInt(2, markId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(int studentId) {
        String deleteMarksSql = "DELETE FROM marks WHERE student_id = ?";
        String deleteStudentSql = "DELETE FROM students WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection()) {
            try (PreparedStatement ps1 = con.prepareStatement(deleteMarksSql)) {
                ps1.setInt(1, studentId);
                ps1.executeUpdate();
            }
            try (PreparedStatement ps2 = con.prepareStatement(deleteStudentSql)) {
                ps2.setInt(1, studentId);
                return ps2.executeUpdate() > 0;
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
            return false;
        }
    }
}