import java.sql.*;
import java.util.*;

public class Patient extends Person {
    private String disease;
    private String doctorName;
    private double consultationFee;

    public Patient(int patientId, String patientName, int age, String disease, String doctorName, double consultationFee) {
        super(patientId, patientName, age);
        this.disease = disease;
        this.doctorName = doctorName;
        this.consultationFee = consultationFee;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    @Override
    public void displayDetails() {
        System.out.println(
            "Patient ID: " + getId() +
            " | Name: " + getName() +
            " | Age: " + getAge() +
            " | Disease: " + disease +
            " | Doctor: " + doctorName +
            " | Fee: " + consultationFee
        );
    }
}