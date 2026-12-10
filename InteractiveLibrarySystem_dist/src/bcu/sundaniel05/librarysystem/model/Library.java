package bcu.sundaniel05.librarysystem.model;

import bcu.sundaniel05.librarysystem.main.LibraryException;
import java.util.*;

public class Library {
    
    private final int loanPeriod = 7;

    // 7.3: the most books one patron can have on loan at once (default 2).
    private int maxBooksPerPatron = 2;
    private final Map<Integer, Patron> patrons = new TreeMap<>();
    private final Map<Integer, Book> books = new TreeMap<>();

    public int getLoanPeriod() {
        return loanPeriod;
    }

    /**
     * Get the maximum number of books a patron can have on loan at once.
     *
     * @return the borrowing limit per patron (default 2)
     */
    public int getMaxBooksPerPatron() {
        return maxBooksPerPatron;
    }

    /**
     * Change the borrowing limit.
     *
     * @param maxBooksPerPatron the new limit, at least 1
     * @throws LibraryException if the limit is less than 1
     */
    public void setMaxBooksPerPatron(int maxBooksPerPatron) throws LibraryException {
        if (maxBooksPerPatron < 1) {
            throw new LibraryException("The borrowing limit must be at least 1.");
        }
        this.maxBooksPerPatron = maxBooksPerPatron;
    }

    public List<Book> getBooks() {
        List<Book> out = new ArrayList<>(books.values());
        return Collections.unmodifiableList(out);
    }

    public Book getBookByID(int id) throws LibraryException {
        if (!books.containsKey(id)) {
            throw new LibraryException("There is no such book with that ID.");
        }
        return books.get(id);
    }

    public Patron getPatronByID(int id) throws LibraryException {
        // TODO: implementation here
        return null;
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Duplicate book ID.");
        }
        books.put(book.getId(), book);
    }

    public void addPatron(Patron patron) {
        // TODO: implementation here
    }
}
 