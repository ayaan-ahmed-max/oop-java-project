package bcu.sundaniel05.librarysystem.data;

import bcu.sundaniel05.librarysystem.model.Library;
import bcu.sundaniel05.librarysystem.model.Patron;
import bcu.sundaniel05.librarysystem.main.LibraryException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

/**
 * Loads and saves patrons in resources/data/patrons.txt.
 * One patron per line: id::name::phone::
 * Email (5.2) and the deleted flag (7.2) get added to the END of the line.
 */
public class PatronDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/patrons.txt";

    /**
     * Read every line of patrons.txt and add each patron to the library.
     *
     * @param library the library to load the patrons into
     * @throws IOException      if the file is missing or can't be read
     * @throws LibraryException if a patron id isn't a number
     */
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        // try-with-resources: the Scanner is closed automatically at the end.
        try (Scanner sc = new Scanner(new File(RESOURCE))) {
            int line_idx = 1;   // line number, only used in error messages
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.trim().isEmpty()) {   // skip blank lines
                    line_idx++;
                    continue;
                }
                // "1::Name::0755::" -> ["1", "Name", "0755", ""]
                // The -1 keeps empty parts instead of dropping them.
                String[] properties = line.split(SEPARATOR, -1);
                try {
                    int id = Integer.parseInt(properties[0]);   // throws if not a number
                    String name = properties[1];
                    String phone = properties[2];
                    library.addPatron(new Patron(id, name, phone));
                } catch (NumberFormatException ex) {
                    // Swap Java's error for ours, naming the broken line.
                    throw new LibraryException("Unable to parse patron id " + properties[0]
                            + " on line " + line_idx + "\nError: " + ex);
                }
                line_idx++;
            }
        }
    }

    /**
     * Write every patron in the library to patrons.txt, one per line.
     *
     * @param library the library whose patrons will be saved
     * @throws IOException if the file can't be written
     */
    @Override
    public void storeData(Library library) throws IOException {
        // FileWriter empties the file first, so it always matches the library.
        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
            for (Patron patron : library.getPatrons()) {
                out.print(patron.getId() + SEPARATOR);
                out.print(patron.getName() + SEPARATOR);
                out.print(patron.getPhone() + SEPARATOR);
                out.println();
            }
        }
    }
}
