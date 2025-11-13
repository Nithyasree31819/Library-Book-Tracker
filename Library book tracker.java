import java.util.*;

// Class representing a single book
class Book {
    private String title;
    private String author;
    private int year;
    private boolean isIssued;

    // Constructor
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isIssued = false;
    }

    // Getters and setters
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public boolean isIssued() { return isIssued; }

    public void issueBook() { isIssued = true; }
    public void returnBook() { isIssued = false; }

    @Override
    public String toString() {
        return String.format("Title: %s | Author: %s | Year: %d | Status: %s",
                title, author, year, (isIssued ? "Issued" : "Available"));
    }
}

// Class to manage library operations
class LibraryManager {
    private List<Book> books = new ArrayList<>();

    // Add a new book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("✅ Book added successfully!");
    }

    // Display all books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("📚 No books in the library yet!");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (Book b : books)
            System.out.println(b);
    }

    // Search for a book by title
    public Book searchBook(String title) {
        for (Book b : books)
            if (b.getTitle().equalsIgnoreCase(title))
                return b;
        return null;
    }

    // Issue a book
    public void issueBook(String title) {
        Book b = searchBook(title);
        if (b == null)
            System.out.println("❌ Book not found!");
        else if (b.isIssued())
            System.out.println("⚠️ Book already issued!");
        else {
            b.issueBook();
            System.out.println("📖 Book issued successfully!");
        }
    }

    // Return a book
    public void returnBook(String title) {
        Book b = searchBook(title);
        if (b == null)
            System.out.println("❌ Book not found!");
        else if (!b.isIssued())
            System.out.println("⚠️ Book is not issued!");
        else {
            b.returnBook();
            System.out.println("✅ Book returned successfully!");
        }
    }

    // Delete a book
    public void deleteBook(String title) {
        Book b = searchBook(title);
        if (b != null) {
            books.remove(b);
            System.out.println("🗑️ Book deleted successfully!");
        } else {
            System.out.println("❌ Book not found!");
        }
    }
}

// Main class
public class LibraryBookTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryManager manager = new LibraryManager();
        int choice;

        do {
            System.out.println("\n====== Library Book Tracker ======");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Delete Book");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter year: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    manager.addBook(new Book(title, author, year));
                    break;

                case 2:
                    manager.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter title to search: ");
                    String searchTitle = sc.nextLine();
                    Book found = manager.searchBook(searchTitle);
                    System.out.println(found != null ? found : "❌ Book not found!");
                    break;

                case 4:
                    System.out.print("Enter title to issue: ");
                    String issueTitle = sc.nextLine();
                    manager.issueBook(issueTitle);
                    break;

                case 5:
                    System.out.print("Enter title to return: ");
                    String returnTitle = sc.nextLine();
                    manager.returnBook(returnTitle);
                    break;

                case 6:
                    System.out.print("Enter title to delete: ");
                    String deleteTitle = sc.nextLine();
                    manager.deleteBook(deleteTitle);
                    break;

                case 0:
                    System.out.println("👋 Exiting... Thank you for using Library Book Tracker!");
                    break;

                default:
                    System.out.println("❗ Invalid choice, try again!");
            }
        } while (choice != 0);

        sc.close();
    }
}

