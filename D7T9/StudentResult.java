import java.sql.*;
import java.util.*;

public class StudentResult {
    private int resultId;
    private int studentId;
    private String studentName;
    private String subject;
    private int marks;
    private String result;

    public StudentResult(int resultId, int studentId, String studentName, String subject, int marks) {
        this.resultId = resultId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.result = (marks >= 40) ? "Pass" : "Fail";
    }

    public StudentResult(int resultId, int studentId, String studentName, String subject, int marks, String result) {
        this.resultId = resultId;
        this.studentId = studentId;
        this.studentName = studentName;
        this.subject = subject;
        this.marks = marks;
        this.result = result;
    }

    public int getResultId() {
        return resultId;
    }

    public void setResultId(int resultId) {
        this.resultId = resultId;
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

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
        this.result = (marks >= 40) ? "Pass" : "Fail";
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }
}