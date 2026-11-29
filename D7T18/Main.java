import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookDAO dao = new BookDAO();
        ArrayList<Book> bookList = dao.fetchAllBooks();
        HashSet<String> uniqueAuthors = new HashSet<>();

        for (Book b : bookList) {
            uniqueAuthors.add(b.getAuthor());
        }

        int choice;
        do {
            System.out.println("\n=== Library Book Management Using ArrayList and HashSet ===");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Display All Unique Authors");
            System.out.println("4. Search Book by ID");
            System.out.println("5. Display Books by Category");
            System.out.println("6. Update Available Copies");
            System.out.println("7. Delete Book");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();

                    System.out.print("Enter Category: ");
                    String category = scanner.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = scanner.nextInt();
                    scanner.nextLine();

                    Book newBook = new Book(id, name, author, category, copies);
                    if (dao.insertBook(newBook)) {
                        bookList.add(newBook);
                        uniqueAuthors.add(author);
                        System.out.println("Book added to MySQL, ArrayList, and author synced to HashSet!");
                    }
                    break;

                case 2:
                    if (bookList.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        for (Book b : bookList) {
                            printBook(b);
                        }
                    }
                    break;

                case 3:
                    displayUniqueAuthors(uniqueAuthors);
                    break;

                case 4:
                    System.out.print("Enter Book ID to search: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    boolean found = false;
                    for (Book b : bookList) {
                        if (b.getBookId() == searchId) {
                            printBook(b);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Book not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Category: ");
                    String searchCategory = scanner.nextLine();

                    boolean catFound = false;
                    for (Book b : bookList) {
                        if (b.getCategory().equalsIgnoreCase(searchCategory)) {
                            printBook(b);
                            catFound = true;
                        }
                    }
                    if (!catFound) {
                        System.out.println("No books found in category: " + searchCategory);
                    }
                    break;

                case 6:
                    System.out.print("Enter Book ID to update copies: ");
                    int updId = scanner.nextInt();

                    System.out.print("Enter New Available Copies: ");
                    int newCopies = scanner.nextInt();
                    scanner.nextLine();

                    if (dao.updateAvailableCopies(updId, newCopies)) {
                        for (Book b : bookList) {
                            if (b.getBookId() == updId) {
                                b.setAvailableCopies(newCopies);
                                break;
                            }
                        }
                        System.out.println("Available copies updated in MySQL and ArrayList!");
                    } else {
                        System.out.println("Book ID not found.");
                    }
                    break;

                case 7:
                    System.out.print("Enter Book ID to delete: ");
                    int delId = scanner.nextInt();
                    scanner.nextLine();

                    if (dao.deleteBook(delId)) {
                        Iterator<Book> iterator = bookList.iterator();
                        while (iterator.hasNext()) {
                            if (iterator.next().getBookId() == delId) {
                                iterator.remove();
                                break;
                            }
                        }
                        uniqueAuthors.clear();
                        for (Book b : bookList) {
                            uniqueAuthors.add(b.getAuthor());
                        }
                        System.out.println("Book deleted from MySQL and removed from ArrayList!");
                        displayUniqueAuthors(uniqueAuthors);
                    } else {
                        System.out.println("Book ID not found.");
                    }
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

    private static void displayUniqueAuthors(HashSet<String> authors) {
        if (authors.isEmpty()) {
            System.out.println("No authors available.");
            return;
        }
        System.out.println("Unique Authors:");
        for (String a : authors) {
            System.out.println("- " + a);
        }
    }

    private static void printBook(Book b) {
        System.out.println(
            "ID: " + b.getBookId() +
            " | Name: " + b.getBookName() +
            " | Author: " + b.getAuthor() +
            " | Category: " + b.getCategory() +
            " | Available Copies: " + b.getAvailableCopies()
        );
    }
}
