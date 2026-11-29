import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();
        int choice;

        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Insert Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Register Library Member");
            System.out.println("4. Search Book by ID");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Display Available Books");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int bookId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Book Name: ");
                    String bookName = scanner.nextLine();

                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = scanner.nextInt();
                    scanner.nextLine();

                    dao.insertBook(new Book(bookId, bookName, author, copies));
                    break;

                case 2:
                    displayBooks(dao.getAllBooks());
                    break;

                case 3:
                    System.out.print("Enter Member ID: ");
                    int memberId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Member Name: ");
                    String memberName = scanner.nextLine();

                    System.out.print("Enter Member Type (Student/Faculty): ");
                    String memberType = scanner.nextLine();

                    LibraryMember member;
                    if ("Student".equalsIgnoreCase(memberType)) {
                        member = new StudentMember(memberId, memberName);
                    } else {
                        member = new FacultyMember(memberId, memberName);
                    }

                    dao.registerMember(member);
                    break;

                case 4:
                    System.out.print("Enter Book ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    Book found = dao.searchBookById(searchId);
                    if (found != null) {
                        printBook(found);
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = scanner.nextInt();
                    scanner.nextLine();
                    dao.issueBook(issueId);
                    break;

                case 6:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = scanner.nextInt();
                    scanner.nextLine();
                    dao.returnBook(returnId);
                    break;

                case 7:
                    displayBooks(dao.getAvailableBooks());
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void displayBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        for (Book b : books) {
            printBook(b);
        }
    }

    private static void printBook(Book b) {
        System.out.println(
            "ID: " + b.getBookId() +
            " | Name: " + b.getBookName() +
            " | Author: " + b.getAuthor() +
            " | Available Copies: " + b.getAvailableCopies()
        );
    }
}
