import java.sql.*;
import java.util.*;

public class PatientDAO {
    public void registerPatient(Patient patient) {
        String sql = "INSERT INTO patients (patientId, patientName, age, disease, doctorName, consultationFee) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, patient.getId());
            ps.setString(2, patient.getName());
            ps.setInt(3, patient.getAge());
            ps.setString(4, patient.getDisease());
            ps.setString(5, patient.getDoctorName());
            ps.setDouble(6, patient.getConsultationFee());

            if (ps.executeUpdate() > 0) {
                System.out.println("Patient registered successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patients";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Patient(
                    rs.getInt("patientId"),
                    rs.getString("patientName"),
                    rs.getInt("age"),
                    rs.getString("disease"),
                    rs.getString("doctorName"),
                    rs.getDouble("consultationFee")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    public Patient searchPatientById(int patientId) {
        String sql = "SELECT * FROM patients WHERE patientId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Patient(
                        rs.getInt("patientId"),
                        rs.getString("patientName"),
                        rs.getInt("age"),
                        rs.getString("disease"),
                        rs.getString("doctorName"),
                        rs.getDouble("consultationFee")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return null;
    }

    public void updateDoctorAssignment(int patientId, String newDoctorName, double newFee) {
        String sql = "UPDATE patients SET doctorName = ?, consultationFee = ? WHERE patientId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, newDoctorName);
            ps.setDouble(2, newFee);
            ps.setInt(3, patientId);

            if (ps.executeUpdate() > 0) {
                System.out.println("Doctor assignment updated successfully!");
            } else {
                System.out.println("Patient ID not found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public void deletePatient(int patientId) {
        String sql = "DELETE FROM patients WHERE patientId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, patientId);

            if (ps.executeUpdate() > 0) {
                System.out.println("Patient record deleted successfully!");
            } else {
                System.out.println("Patient ID not found.");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}