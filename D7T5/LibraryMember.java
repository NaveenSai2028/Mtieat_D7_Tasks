import java.sql.*;
import java.util.*;

public abstract class LibraryMember {
    private int memberId;
    private String memberName;

    public LibraryMember(int memberId, String memberName) {
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public abstract String getMemberType();
    public abstract int calculateBorrowLimit();
}
