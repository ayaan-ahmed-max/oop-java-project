package bcu.sundaniel05.librarysystem.commands;

import bcu.sundaniel05.librarysystem.main.LibraryException;
import bcu.sundaniel05.librarysystem.model.Library;
import bcu.sundaniel05.librarysystem.model.Patron;

import java.time.LocalDate;
import java.util.List;

/**
 * Prints every patron in the library (typed as "listpatrons").
 * Works the same way as the provided ListBooks command.
 */
public class ListPatrons implements Command {

    /**
     * Print "Patron #1 - Name" for every patron, then the total.
     *
     * @param library     the library whose patrons will be listed
     * @param currentDate today's date (not used here)
     * @throws LibraryException never thrown here, but required by Command
     */
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // A read-only list: this command can look but can't change anything.
        List<Patron> patrons = library.getPatrons();

        // Run the block once for each patron in the list.
        for (Patron patron : patrons) {
            System.out.println("Patron #" + patron.getId() + " - " + patron.getName());
        }
        System.out.println(patrons.size() + " patron(s)");
    }
}
