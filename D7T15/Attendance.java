import java.sql.*;
import java.util.*;

public class Attendance {
    private int attendanceId;
    private int studentId;
    private String studentName;
    private int totalClasses;
    private int attendedClasses;
    private double attendancePercentage;

    public Attendance(int attendanceId, int studentId, String studentName, int totalClasses, int attendedClasses) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
        this.attendancePercentage = calculatePercentage(totalClasses, attendedClasses);
    }

    public Attendance(int attendanceId, int studentId, String studentName, int totalClasses, int attendedClasses, double attendancePercentage) {
        this.attendanceId = attendanceId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
        this.attendancePercentage = attendancePercentage;
    }

    public static double calculatePercentage(int totalClasses, int attendedClasses) {
        if (totalClasses == 0) {
            return 0.0;
        }
        return (attendedClasses * 100.0) / totalClasses;
    }

    public int getAttendanceId() {
        return attendanceId;
    }

    public void setAttendanceId(int attendanceId) {
        this.attendanceId = attendanceId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getTotalClasses() {
        return totalClasses;
    }

    public void setTotalClasses(int totalClasses) {
        this.totalClasses = totalClasses;
        this.attendancePercentage = calculatePercentage(this.totalClasses, this.attendedClasses);
    }

    public int getAttendedClasses() {
        return attendedClasses;
    }

    public void setAttendedClasses(int attendedClasses) {
        this.attendedClasses = attendedClasses;
        this.attendancePercentage = calculatePercentage(this.totalClasses, this.attendedClasses);
    }

    public double getAttendancePercentage() {
        return attendancePercentage;
    }

    public void setAttendancePercentage(double attendancePercentage) {
        this.attendancePercentage = attendancePercentage;
    }
}