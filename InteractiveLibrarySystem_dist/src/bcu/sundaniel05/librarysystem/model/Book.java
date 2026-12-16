package bcu.sundaniel05.librarysystem.model;

import bcu.sundaniel05.librarysystem.main.LibraryException;
import java.time.LocalDate;

public class Book {
    
    private int id;
    private String title;
    private String author;
    private String publicationYear;

    private Loan loan;

    public Book(int id, String title, String author, String publicationYear) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public int getId() {
        return id;
    } 

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }
	
    public String getDetailsShort() {
        return "Book #" + id + " - " + title;
    }

    /**
     * Get detailed info for the book.
     *
     * The details include the book's ID, title, author, publication year and
     * status. If the book is on loan, they also include the patron's ID, name
     * and phone number, together with the loan's due date.
     *
     * @return detailed information about the book as String
     */
    public String getDetailsLong() {
        String details = "Book #" + id
                + "\nTitle: " + title
                + "\nAuthor: " + author
                + "\nPublication year: " + publicationYear
                + "\nStatus: " + getStatus();

        if (isOnLoan()) {
            Patron patron = loan.getPatron();
            details += "\nBorrowed by: Patron #" + patron.getId()
                    + "\nName: " + patron.getName()
                    + "\nPhone: " + patron.getPhone()
                    + "\nDue date: " + getDueDate();
        }

        return details;
    }
    
    public boolean isOnLoan() {
        return (loan != null);
    }
    
    /**
     * Get the book status.
     *
     * @return "On loan" if the book is on loan, or "Available" otherwise
     */
    public String getStatus() {
        return isOnLoan() ? "On loan" : "Available";
    }

    /**
     * Get the due date of a book that is on loan.
     *
     * @return the loan's due date if the book is on loan, or null otherwise
     */
    public LocalDate getDueDate() {
        return isOnLoan() ? loan.getDueDate() : null;
    }
    
    public void setDueDate(LocalDate dueDate) throws LibraryException {
        // TODO: implementation here
    }

    public Loan getLoan() {
        return loan;
    }

    public void setLoan(Loan loan) {
        this.loan = loan;
    }

    public void returnToLibrary() {
        loan = null;
    }
}
