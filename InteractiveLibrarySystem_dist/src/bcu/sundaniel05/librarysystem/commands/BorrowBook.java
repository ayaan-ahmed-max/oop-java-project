package bcu.sundaniel05.librarysystem.commands;

import bcu.sundaniel05.librarysystem.main.LibraryException;
import bcu.sundaniel05.librarysystem.model.Book;
import bcu.sundaniel05.librarysystem.model.Library;
import bcu.sundaniel05.librarysystem.model.Patron;

import java.time.LocalDate;

/**
 * Lends a book to a patron (typed as "borrow patronId bookId").
 */
public class BorrowBook implements Command {

    // Set once in the constructor and never changed ("final").
    private final int patronId;
    private final int bookId;

    /**
     * Create a new BorrowBook instance.
     *
     * @param patronId the id of the patron that will borrow the book
     * @param bookId   the id of the book that will be borrowed
     */
    public BorrowBook(int patronId, int bookId) {
        this.patronId = patronId;
        this.bookId = bookId;
    }

    /**
     * Lend the book to the patron and print the due date.
     *
     * @param library     the library holding the book and the patron
     * @param currentDate today's date, used as the loan's start date
     * @throws LibraryException if the book or patron doesn't exist, the book
     *                          is already on loan, or the patron has reached
     *                          the borrowing limit
     */
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // 1. Find both objects. An unknown ID throws and stops here.
        Patron patron = library.getPatronByID(patronId);
        Book book = library.getBookByID(bookId);

        // 7.3: refuse if the patron already has the maximum number of books.
        // It's checked here, not in Patron, so loading saved loans is never blocked.
        int limit = library.getMaxBooksPerPatron();
        if (patron.getBooks().size() >= limit) {
            throw new LibraryException("Patron #" + patronId + " already has the maximum of "
                    + limit + " books on loan.");
        }

        // 2. Due date = today + loan period (7 days, set in Library).
        LocalDate dueDate = currentDate.plusDays(library.getLoanPeriod());

        // 3. The Patron applies the "already on loan" rule, so the GUI gets it too.
        patron.borrowBook(book, currentDate, dueDate);

        // 4. Only reached if nothing above threw.
        System.out.println("Book #" + book.getId() + " issued to patron #" + patronId
                + ". Due date: " + dueDate + ".");
    }
}
