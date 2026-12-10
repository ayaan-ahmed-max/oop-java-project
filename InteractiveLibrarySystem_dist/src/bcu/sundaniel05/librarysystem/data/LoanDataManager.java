package bcu.sundaniel05.librarysystem.data;

import bcu.sundaniel05.librarysystem.main.LibraryException;
import bcu.sundaniel05.librarysystem.model.Book;
import bcu.sundaniel05.librarysystem.model.Library;
import bcu.sundaniel05.librarysystem.model.Loan;
import bcu.sundaniel05.librarysystem.model.Patron;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Loads and saves active loans in resources/data/loans.txt.
 * One loan per line: patronId::bookId::startDate::dueDate:: (dates as yyyy-MM-dd)
 * Loans load AFTER books and patrons, because each loan links existing ones.
 */
public class LoanDataManager implements DataManager {

    /** The path to loans.txt file that is used as storage for loan data. */
    public final String RESOURCE = "./resources/data/loans.txt";

    /**
     * Read every line of loans.txt and rebuild each loan between its book and patron.
     *
     * @param library the library to load the loans into
     * @throws IOException      if the file is missing or can't be read
     * @throws LibraryException if a line has a bad id or date, or refers to a
     *                          book or patron that doesn't exist
     */
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        try (Scanner sc = new Scanner(new File(RESOURCE))) {
            int line_idx = 1;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.trim().isEmpty()) {
                    line_idx++;
                    continue;
                }
                String[] properties = line.split(SEPARATOR, -1);
                try {
                    int patronId = Integer.parseInt(properties[0]);
                    int bookId = Integer.parseInt(properties[1]);
                    LocalDate startDate = LocalDate.parse(properties[2]);   // "2026-12-10" -> date
                    LocalDate dueDate = LocalDate.parse(properties[3]);

                    // Find the real objects already loaded. Unknown IDs throw.
                    Patron patron = library.getPatronByID(patronId);
                    Book book = library.getBookByID(bookId);

                    // Rebuild both sides of the link, the same as borrowing does.
                    Loan loan = new Loan(patron, book, startDate, dueDate);
                    book.setLoan(loan);
                    patron.addBook(book);
                    // borrowBook() isn't used on purpose: restoring saved loans
                    // must not be blocked by borrowing rules like the limit (7.3).
                } catch (NumberFormatException ex) {
                    throw new LibraryException("Unable to parse id on line " + line_idx
                            + " of loans.txt\nError: " + ex);
                } catch (DateTimeParseException ex) {
                    throw new LibraryException("Unable to parse date on line " + line_idx
                            + " of loans.txt\nError: " + ex);
                } catch (ArrayIndexOutOfBoundsException ex) {
                    throw new LibraryException("Missing data on line " + line_idx
                            + " of loans.txt");
                }
                line_idx++;
            }
        }
    }

    /**
     * Write every active loan to loans.txt, one per line.
     *
     * @param library the library whose loans will be saved
     * @throws IOException if the file can't be written
     */
    @Override
    public void storeData(Library library) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
            // Each active loan belongs to exactly one patron, so going through
            // every patron's books finds every loan exactly once.
            for (Patron patron : library.getPatrons()) {
                for (Book book : patron.getBooks()) {
                    Loan loan = book.getLoan();
                    out.print(patron.getId() + SEPARATOR);
                    out.print(book.getId() + SEPARATOR);
                    out.print(loan.getStartDate() + SEPARATOR);   // prints as yyyy-MM-dd
                    out.print(loan.getDueDate() + SEPARATOR);
                    out.println();
                }
            }
        }
    }
}
