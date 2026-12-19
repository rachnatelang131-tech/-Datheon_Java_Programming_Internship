
package library.service;

import library.model.Book;
import library.model.Member;
import library.model.IssueRecord;

import java.util.ArrayList;

public class LibraryService {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<IssueRecord> records = new ArrayList<>();

    // Add a book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Display all books
    public void displayBooks() {

        for (Book book : books) {
            book.displayBook();
        }
    }

    // Find book using ISBN
    public Book findBook(String isbn) {

        for (Book book : books) {

            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }

        return null;
    }

    // Issue a book
    public void issueBook(String isbn, Member member) {

        Book book = findBook(isbn);

        if (book == null) {
            System.out.println("Book not found!");
        }
        else if (!book.isAvailable()) {
            System.out.println("Book is already issued!");
        }
        else {

            book.setAvailable(false);

            IssueRecord record =
                    new IssueRecord(book, member);

            records.add(record);

            System.out.println("Book issued successfully!");
            System.out.println("Due Date: " + record.getDueDate());
        }
    }

    // Return a book
    public void returnBook(String isbn) {

        for (IssueRecord record : records) {

            if (record.getBook().getIsbn().equals(isbn)
                    && !record.getBook().isAvailable()) {

                record.returnBook();

                System.out.println("Book returned successfully!");

                System.out.println("Overdue Fine: Rs. "
                        + record.calculateFine());

                return;
            }
        }

        System.out.println("No active issue record found!");
    }
}
