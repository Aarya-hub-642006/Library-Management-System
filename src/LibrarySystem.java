import java.util.*;

public class LibrarySystem implements Library {
    ArrayList<String> books;

    LibrarySystem() {
        books = FileHandler.loadBooks();
    }

    public void addBook(String name) {
        books.add(name);
        FileHandler.saveBooks(books);
        System.out.println("✅ Book added successfully!");
    }

    public void showBooks() {
        System.out.println("\n📚 Available Books:");
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            for (String b : books) {
                System.out.println("- " + b);
            }
        }
    }

    public void issueBook(String name) {
        if (books.remove(name)) {
            FileHandler.saveBooks(books);
            System.out.println("📖 Book issued successfully!");
        } else {
            System.out.println("❌ Book not found.");
        }
    }

    public void returnBook(String name, int daysLate) {
        books.add(name);
        FileHandler.saveBooks(books);

        int fine = daysLate * 5;
        System.out.println("📥 Book returned!");

        if (daysLate > 0) {
            System.out.println("💰 Fine: ₹" + fine);
        }
    }
}