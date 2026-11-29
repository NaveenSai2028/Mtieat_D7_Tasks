import java.sql.*;
import java.util.*;

public interface ResultOperations {
    void insertMarks(StudentResult studentResult);
    List<StudentResult> getMarksByStudentId(int studentId);
    void updateMarks(int resultId, int newMarks);
    List<StudentResult> getStudentsAbove80();
    double getAverageMarks();
    int getHighestMarks();
}
