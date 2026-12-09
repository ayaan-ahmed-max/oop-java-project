package bcu.sundaniel05.librarysystem.model;

import java.time.LocalDate;

/**
 * A Loan links one Book to the Patron who has borrowed it, together with
 * the date the loan started and the date the book must be returned by.
 *
 * The Loan is stored on the Book (see Book.setLoan), and the Book is stored
 * in the Patron's list of borrowed books, so either side can reach the other
 * through this one object.
 */

public class Loan {

    // Private fields: other classes can only read or change them through the
    // getters and setters below i.e encapsulation.
    // Patron and Book are references: the Loan points at the real objects in
    // the Library, not at copies of them and not at their IDs.

    
    private Patron patron;
    private Book book;
    private LocalDate startDate;   // LocalDate = a date with no time
    private LocalDate dueDate;

    /** Create a new Loan instance.
     * The constructor initialises a new Loan instance using all the mandatory
     * fields of the class.
     *
     * @param patron    the patron that borrowed the book
     * @param book      the book that is on loan
     * @param startDate the start date of the loan as LocalDate
     * @param dueDate   the due date of the loan as LocalDate */

    public Loan(Patron patron, Book book, LocalDate startDate, LocalDate dueDate) {
        // "this.patron" is the field above; "patron" on its own is the value
        // passed in. Each line copies the passed-in value into its field.

        this.patron = patron;
        this.book = book;
        this.startDate = startDate;
        this.dueDate = dueDate;
    }
    
    /*
    * Get the loan's patron object.
    * @return the loan's patron
    *  */
    public Patron getPatron(){
        return patron;
    }

    /* set the loan's object
    @param patron the patron object that will be set as the loan's patron
    */
   public void setPatron(Patron patron){
        this.patron = patron;
   }

   /**
    * get the loan's due date.
    * @return the loan's due date as localdate
    */
   public LocalDate getDueDate() {
    return dueDate;
   }

   /**
    * set the loan's due date used when a loan is renewed
    * @param duedate the LocalDate value that will be set as the loan's due date
    */
   public void setDueDate(LocalDate dueDate) {
    this.dueDate = dueDate;
   }
}
 