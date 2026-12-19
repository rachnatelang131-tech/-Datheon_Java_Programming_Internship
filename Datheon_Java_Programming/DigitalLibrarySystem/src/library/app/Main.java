
package library.app;

import library.model.Book;
import library.model.Member;
import library.service.LibraryService;

public class Main {

    public static void main(String[] args) {

        LibraryService library = new LibraryService();

        Member member1 =
                new Member(101, "Rachna");

        // Adding books
        library.addBook(
                new Book("Java Programming",
                        "James Gosling", "101"));

        library.addBook(
                new Book("Python Basics",
                        "Guido", "102"));

        // Display books
        System.out.println("\nLIBRARY BOOKS");

        library.displayBooks();

        // Issue book
        System.out.println("\nISSUING BOOK");

        library.issueBook("101", member1);

        // Display updated books
        System.out.println("\nUPDATED BOOK STATUS");

        library.displayBooks();

        // Return book
        System.out.println("\nRETURNING BOOK");

        library.returnBook("101");

        // Display final status
        System.out.println("\nFINAL BOOK STATUS");

        library.displayBooks();
    }
}
