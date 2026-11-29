import java.sql.*;
import java.util.*;

public class LibraryDAO {
    public void insertBook(Book book) {
        String sql = "INSERT INTO books (bookId, bookName, author, availableCopies) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getAvailableCopies());

            if (ps.executeUpdate() > 0) {
                System.out.println("Book inserted successfully!");
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Book(
                    rs.getInt("bookId"),
                    rs.getString("bookName"),
                    rs.getString("author"),
                    rs.getInt("availableCopies")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }

    public void registerMember(LibraryMember member) {
        String sql = "INSERT INTO members (memberId, memberName, memberType) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getMemberName());
            ps.setString(3, member.getMemberType());

            if (ps.executeUpdate() > 0) {
                System.out.println("Member registered successfully! Borrow Limit: " + member.calculateBorrowLimit());
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public Book searchBookById(int bookId) {
        String sql = "SELECT * FROM books WHERE bookId = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Book(
                        rs.getInt("bookId"),
                        rs.getString("bookName"),
                        rs.getString("author"),
                        rs.getInt("availableCopies")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return null;
    }

    public void issueBook(int bookId) {
        Book book = searchBookById(bookId);
        if (book != null && book.getAvailableCopies() > 0) {
            String sql = "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId = ?";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, bookId);
                if (ps.executeUpdate() > 0) {
                    System.out.println("Book issued successfully!");
                }
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        } else {
            System.out.println("Book unavailable or invalid Book ID.");
        }
    }

    public void returnBook(int bookId) {
        Book book = searchBookById(bookId);
        if (book != null) {
            String sql = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId = ?";
            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, bookId);
                if (ps.executeUpdate() > 0) {
                    System.out.println("Book returned successfully!");
                }
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        } else {
            System.out.println("Invalid Book ID.");
        }
    }

    public List<Book> getAvailableBooks() {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE availableCopies > 0";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Book(
                    rs.getInt("bookId"),
                    rs.getString("bookName"),
                    rs.getString("author"),
                    rs.getInt("availableCopies")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
        return list;
    }
}
