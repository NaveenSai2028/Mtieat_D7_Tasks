import java.sql.*;
import java.util.*;

public class StudentMember extends LibraryMember {
    public StudentMember(int memberId, String memberName) {
        super(memberId, memberName);
    }

    @Override
    public String getMemberType() {
        return "Student";
    }

    @Override
    public int calculateBorrowLimit() {
        return 3;
    }
}
