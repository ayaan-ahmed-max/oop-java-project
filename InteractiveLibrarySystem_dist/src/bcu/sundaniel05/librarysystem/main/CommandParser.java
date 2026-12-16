package bcu.sundaniel05.librarysystem.main;

import bcu.sundaniel05.librarysystem.commands.LoadGUI;
import bcu.sundaniel05.librarysystem.commands.ListBooks;
import bcu.sundaniel05.librarysystem.commands.AddBook;
import bcu.sundaniel05.librarysystem.commands.BorrowBook;
import bcu.sundaniel05.librarysystem.commands.ListPatrons;
import bcu.sundaniel05.librarysystem.commands.Command;
import bcu.sundaniel05.librarysystem.commands.Help;
import bcu.sundaniel05.librarysystem.commands.ShowBook;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class CommandParser {
    
    public static Command parse(String line) throws IOException, LibraryException {
        try {
            String[] parts = line.split(" ", 3);
            String cmd = parts[0];

            // TODO: Link your implemented features to commands here 
            if (cmd.equals("addbook")) {
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Title: ");
                String title = br.readLine();
                System.out.print("Author: ");
                String author = br.readLine();
                System.out.print("Publication Year: ");
                String publicationYear = br.readLine();
                
                return new AddBook(title, author, publicationYear);
            } else if (cmd.equals("addpatron")) {
                
            } else if (cmd.equals("loadgui")) {
                return new LoadGUI();
            } else if (parts.length == 1) {
                if (line.equals("listbooks")) {
                    return new ListBooks();
                } else if (line.equals("listpatrons")) {
                    return new ListPatrons();
                } else if (line.equals("help")) {
                    return new Help();
                }
            } else if (parts.length == 2) {
                int id = Integer.parseInt(parts[1]);

                if (cmd.equals("showbook")) {
                    return new ShowBook(id);
                } else if (cmd.equals("showpatron")) {
                    
                }
            } else if (parts.length == 3) {
                // "borrow 1 15" is split into ["borrow", "1", "15"]:
                // parts[1] is the patron ID and parts[2] is the book ID.
                // parseInt turns the text "1" into the number 1; if it isn't a
                // number, it throws and we end up at "Invalid command." below.
                int patronID = Integer.parseInt(parts[1]);
                int bookID = Integer.parseInt(parts[2]);

                if (cmd.equals("borrow")) {
                    // "borrow 1 15" -> patron #1 borrows book #15
                    return new BorrowBook(patronID, bookID);
                } else if (cmd.equals("renew")) {
                    
                } else if (cmd.equals("return")) {
                    
                }
            }
        } catch (NumberFormatException ex) {

        }

        throw new LibraryException("Invalid command.");
    }
}
