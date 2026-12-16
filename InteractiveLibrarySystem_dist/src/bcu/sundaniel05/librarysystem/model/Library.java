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
     * Get a list of all patrons (members) of the library.
     *
     * @return an unmodifiable List of all patrons in the library
     */
    public List<Patron> getPatrons() {
        List<Patron> out = new ArrayList<>(patrons.values());
        return Collections.unmodifiableList(out);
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

    /**
     * Get a patron (member) of the library based on their id.
     *
     * The function looks in the collection of all the patrons
     * and returns the patron that its id matches the given one.
     * If a patron with that id does not exist, the function
     * throws a LibraryException with a message indicating
     * that there is no patron with that id.
     *
     * @param id the id of the patron to be found
     * @return the Patron with id matching the one given as argument to the function
     * @throws LibraryException if a patron with that id does not exist in the library
     */
    public Patron getPatronByID(int id) throws LibraryException {
        if (!patrons.containsKey(id)) {
            throw new LibraryException("There is no such patron with that ID.");
        }
        return patrons.get(id);
    }

    public void addBook(Book book) {
        if (books.containsKey(book.getId())) {
            throw new IllegalArgumentException("Duplicate book ID.");
        }
        books.put(book.getId(), book);
    }

    /**
     * Add a patron to the library.
     *
     * The function adds a patron to the collection of all patrons
     * of the library. If a patron with that id already exists
     * in the library, the function throws an IllegalArgumentException
     * with a message indicating that there is already a patron
     * with that id in the library.
     *
     * @param patron the Patron to be added to the library
     * @throws IllegalArgumentException if a patron with that id already exists
     */
    public void addPatron(Patron patron) {
        if (patrons.containsKey(patron.getId())) {
            throw new IllegalArgumentException("Duplicate patron ID.");
        }
        patrons.put(patron.getId(), patron);
    }
}
