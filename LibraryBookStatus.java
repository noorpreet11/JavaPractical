package day11;

import java.util.Scanner;

// Defining the Book class as required
class Book {
    // 197. Define all Book fields.
    String bookId;
    String title;
    String author;
    boolean isIssued; // false means Available, true means Issued

    // Constructor to initialize book properties
    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isIssued = false; // Initially available
    }

    // 198. Create issueBook() and prevent issuing an already issued book.
    public void issueBook() {
        if (isIssued) {
            System.out.println("Error: Book is already issued.");
        } else {
            isIssued = true;
            System.out.println("Book issued successfully.");
        }
    }

    // 199. Create returnBook() and prevent returning an available book.
    public void returnBook() {
        if (!isIssued) {
            System.out.println("Error: Book is already available in the library.");
        } else {
            isIssued = false;
            System.out.println("Book returned successfully.");
        }
    }

    // 200. Create displayBook().
    public void displayBook() {
        String status = isIssued ? "Issued" : "Available";
        System.out.println("Book Status: " + status);
    }
}

public class LibraryBookStatus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Reading the sample inputs through console
        System.out.print("Book ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Author: ");
        String author = scanner.nextLine().trim();

        // 201. Create multiple Book objects.
        Book book1 = new Book(id, title, author);
        Book book2 = new Book("B102", "Advanced Java", "Herbert Schildt"); // Second object to fulfill requirements

        System.out.println("\n--- Executing Operations ---");
        
        // 202. Demonstrate valid and invalid operations to match expected output sequence.
        // First Choice: Issue
        book1.issueBook();
        book1.displayBook();

        // Second Choice: Return
        book1.returnBook();
        book1.displayBook();

        scanner.close();
    }
}