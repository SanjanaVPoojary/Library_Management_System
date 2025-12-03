import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean isIssued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }
}

public class LibrarySystem {
    static Scanner scanner = new Scanner(System.in);
    static Map<Integer, Book> books = new HashMap<>();
    static int nextId = 1;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    static void addBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author name: ");
        String author = scanner.nextLine();
        Book book = new Book(nextId++, title, author);
        books.put(book.id, book);
        System.out.println("Book added with ID: " + book.id);
    }

    static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\nID | Title | Author | Issued");
        for (Book book : books.values()) {
            System.out.printf("%d | %s | %s | %s\n", book.id, book.title, book.author, book.isIssued ? "Yes" : "No");
        }
    }

    static void issueBook() {
        System.out.print("Enter book ID to issue: ");
        int id = scanner.nextInt();
        Book book = books.get(id);
        if (book != null && !book.isIssued) {
            book.isIssued = true;
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book not available or invalid ID.");
        }
    }

    static void returnBook() {
        System.out.print("Enter book ID to return: ");
        int id = scanner.nextInt();
        Book book = books.get(id);
        if (book != null && book.isIssued) {
            book.isIssued = false;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Invalid ID or book was not issued.");
        }
    }
}