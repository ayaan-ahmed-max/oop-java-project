package bcu.sundaniel05.librarysystem.commands;

import bcu.sundaniel05.librarysystem.main.LibraryException;
import bcu.sundaniel05.librarysystem.model.Book;
import bcu.sundaniel05.librarysystem.model.Library;
import java.time.LocalDate;

/**
 * Shows detailed information about a specific book.
 *
 * If the book is on loan, the details include the patron who borrowed it and
 * the loan's due date.
 */
public class ShowBook implements Command {

    private final int bookId;

    /**
     * Create a new ShowBook instance.
     *
     * @param bookId the ID of the book whose details will be displayed
     */
    public ShowBook(int bookId) {
        this.bookId = bookId;
    }

    /**
     * Display the requested book's details.
     *
     * @param library the library containing the book
     * @param currentDate the current date, not needed for this read-only command
     * @throws LibraryException if a book with this ID does not exist
     */
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        Book book = library.getBookByID(bookId);
        System.out.println(book.getDetailsLong());
    }
}
