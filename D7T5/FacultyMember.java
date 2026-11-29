import java.sql.*;
import java.util.*;

public class FacultyMember extends LibraryMember {
    public FacultyMember(int memberId, String memberName) {
        super(memberId, memberName);
    }

    @Override
    public String getMemberType() {
        return "Faculty";
    }

    @Override
    public int calculateBorrowLimit() {
        return 10;
    }
}