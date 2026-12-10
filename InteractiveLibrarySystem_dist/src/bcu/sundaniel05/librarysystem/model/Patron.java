package bcu.sundaniel05.librarysystem.model;

import bcu.sundaniel05.librarysystem.main.LibraryException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Patron {
    
    private int id;
    private String name;
    private String phone;
    private final List<Book> books = new ArrayList<>();
    
    // TODO: implement constructor here
    
    /**
     * Borrow a book from the library. The loan starts today.
     *
     * @param book    the book that will be borrowed by the patron
     * @param dueDate the date the book must be returned by
     * @throws LibraryException if the book is currently on loan
     */
    public void borrowBook(Book book, LocalDate dueDate) throws LibraryException {
        // The Javadoc version has no start date, so use today and pass the
        // work to the version below. The rules then live in one place.
        borrowBook(book, LocalDate.now(), dueDate);
    }

    /**
     * Borrow a book from the library, with an explicit start date.
     *
     * @param book      the book that will be borrowed by the patron
     * @param startDate the date the loan starts
     * @param dueDate   the date the book must be returned by
     * @throws LibraryException if the book is currently on loan
     */
    public void borrowBook(Book book, LocalDate startDate, LocalDate dueDate) throws LibraryException {
        // A book can only be on one loan at a time.
        if (book.isOnLoan()) {
            // Throwing stops here, so nothing below runs and nothing changes.
            throw new LibraryException("Book #" + book.getId() + " is currently on loan.");
        }
        // "this" is the patron doing the borrowing.
        Loan loan = new Loan(this, book, startDate, dueDate);
        book.setLoan(loan);   // the book now knows its loan and its borrower
        addBook(book);        // the patron's list now includes the book
    }

    

    public void renewBook(Book book, LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
    }

    public void returnBook(Book book) throws LibraryException {
        // TODO: implementation here
    }
    
    /**
     * Add a book to the patron's list of borrowed books.
     * Used by borrowBook and when loading loans from the file.
     *
     * @param book the book to add; it should already have its loan set
     */
    public void addBook(Book book) {
        // "books" is the private list at the top of this class. Only Patron's
        // own methods can add to it (encapsulation).
        books.add(book);
    }
}
 