
package library.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueRecord {

    private Book book;
    private Member member;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public IssueRecord(Book book, Member member) {

        this.book = book;
        this.member = member;

        issueDate = LocalDate.now();
        dueDate = issueDate.plusDays(14);
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public double calculateFine() {

        LocalDate actualReturnDate =
                returnDate == null ? LocalDate.now() : returnDate;

        if (actualReturnDate.isAfter(dueDate)) {

            long overdueDays =
                    ChronoUnit.DAYS.between(dueDate, actualReturnDate);

            return overdueDays * 10;
        }

        return 0;
    }

    public void returnBook() {
        returnDate = LocalDate.now();
        book.setAvailable(true);
    }
}
