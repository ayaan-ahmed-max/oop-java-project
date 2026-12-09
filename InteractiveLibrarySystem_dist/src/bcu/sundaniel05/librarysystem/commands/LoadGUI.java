package bcu.sundaniel05.librarysystem.commands;

import bcu.sundaniel05.librarysystem.gui.MainWindow;
import bcu.sundaniel05.librarysystem.model.Library;
import bcu.sundaniel05.librarysystem.main.LibraryException;
import java.time.LocalDate;

public class LoadGUI implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        new MainWindow(library);
    }
    
}
 