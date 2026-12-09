# CMP5332 Interactive Library System: Group Plan

**Group:** Sun-Daniel-05 | **Module leader:** Dr Quanbin Sun | **Version:** 9 December 2026

Sources: the assessment checklist (`[CMP5332 OOP] Assessment Checklist 26-27.docx`), the skeleton code zip, the Javadoc zip and the viva schedule (`Daniel_CMP5332_Viva_Schedule.xlsx`). Anything the files do not answer is in **Open questions** at the end.

---

## 1. Team and goal

| | |
|---|---|
| **Ayaan Ahmed** | Coordinator. Owns the repository and merges every pull request. Implements borrowing, saving and loading, the unit tests, and the Add Patron, Delete and Issue screens. |
| **Haarisah Hussain** | Owns the Patron side: adding, showing and returning, email, the Patrons screens, deleting patrons, the delete Javadoc and loan history. |
| **Hussain Mansour (Husray)** | Owns the Book side: showing and renewing, publisher, the book click popup, auto-save with rollback, deleting books, and the Return and Renew screens. |

- **Target band:** 80% and over. This means all 25 features, from 4.1 to 8.4.
- **80% band finished by:** Saturday 19 December 2026. Every feature from 4.1 to 8.4 is merged, tested and reviewed by then (the group's own deadline, before the 20th).
- **Viva:** Monday 11 January 2027, 12:15. All three of us are in the same slot, according to the Daniel viva schedule.
- **Name note:** this plan says "Husray" so he isn't confused with Haarisah Hussain. Official documents use **Hussain Mansour**.

---

## 2. Skeleton map (read this before writing any code)

Terms used below: a **class** is a blueprint for objects. A **method** is a function that belongs to a class. A **TODO** is a placeholder the module team left for us to fill in. A **Command** is a class that performs one user action.

### Classes in the skeleton

| Package | Class | What it does | Already implemented | TODO | Changed by features |
|---|---|---|---|---|---|
| main | `Main` | Starts the program. Loads data, reads commands in a loop, saves on `exit`. | All of it | Nothing | 6.5 |
| main | `CommandParser` | Turns a typed line into a Command object | `addbook`, `listbooks`, `help`, `loadgui`; parsing of IDs | Branches for `addpatron`, `listpatrons`, `showbook`, `showpatron`, `borrow`, `renew` and `return` are empty | 4.1, 4.2, 4.3, 4.4, 4.5, 4.6, 4.7, 5.1, 5.2, 7.1, 7.2, 8.1 |
| main | `LibraryException` | Our own error type for problems the user causes | All of it | Nothing | None |
| commands | `Command` (interface) | The contract every command follows: `execute(library, currentDate)`. Also holds the help text. | All of it | Nothing | Every new command adds a help line. 6.5 adds a default method. |
| commands | `AddBook` | Creates a book with the next free ID | **Done (example)** | Nothing | 5.1 |
| commands | `AddPatron` | Creates a patron | Constructor | `execute()` | 4.1, 5.2 |
| commands | `ListBooks` | Prints every book | **Done (example)** | Nothing | 7.1 (hide deleted books) |
| commands | `Help` | Prints the help text | **Done** | Nothing | None |
| commands | `LoadGUI` | Opens the main window | **Done** | Nothing | None |
| data | `DataManager` (interface) | The contract for loading and saving one file. Defines the `::` separator. | All of it | Nothing | None |
| data | `BookDataManager` | Loads and saves `books.txt` | **Done (example)** | Nothing | 5.1, 7.1 |
| data | `PatronDataManager` | Loads and saves `patrons.txt` | Nothing | `loadData()`, `storeData()` | 4.8, 5.2, 7.2 |
| data | `LoanDataManager` | Loads and saves `loans.txt` | Nothing | `loadData()`, `storeData()` | 4.8, 8.1 |
| data | `LibraryData` | Runs every data manager in turn | Load and store loops | Two lines to uncomment so it uses the patron and loan managers | 4.8, 6.5 |
| model | `Book` | A book and its current loan | Fields, getters, setters, `getDetailsShort()`, `isOnLoan()`, `setLoan()`, `returnToLibrary()` | `getDetailsLong()`, `getStatus()`, `getDueDate()`, `setDueDate()` | 4.2, 4.7, 5.1, 7.1 |
| model | `Patron` | A library member and the books they hold | Fields only | Constructor, getters and setters, `getBooks()`, `borrowBook()`, `renewBook()`, `returnBook()`, `addBook()` | 4.1, 4.3, 4.5, 4.6, 4.7, 5.2, 7.2, 8.1 |
| model | `Loan` | Links one book to one patron, with start and due dates | Fields only | Constructor, getters, setters | 4.5, 8.1 |
| model | `Library` | Holds every book and patron in `TreeMap`s (collections kept sorted by ID) | `getBooks()`, `getBookByID()`, `addBook()`, `getLoanPeriod()` (7 days) | `getPatronByID()`, `addPatron()`, plus `getPatrons()` (in the Javadoc but missing from the code) | 4.1, 6.5, 7.3 |
| gui | `MainWindow` | The main window with Admin, Books and Patrons menus | Menu bar, Books > View (`displayBooks()`), Books > Add | Every other menu branch is empty | 6.1, 6.2, 6.3, 6.4, 7.1, 7.2, 7.4, 8.2, 8.3, 8.4 |
| gui | `AddBookWindow` | Popup form for adding a book, using the `AddBook` command | **Done (example of a GUI calling a Command)** | Nothing | 5.1 |

### Classes in the Javadoc that the skeleton does not contain (we create them)

| Class | Constructor in the Javadoc | Feature |
|---|---|---|
| `ListPatrons` | `ListPatrons()` | 4.4 |
| `ShowBook` | `ShowBook(int bookId)` | 4.2 |
| `ShowPatron` | `ShowPatron(int patronId)` | 4.3 |
| `BorrowBook` | `BorrowBook(int patronId, int bookId)` | 4.5 |
| `ReturnBook` | `ReturnBook(int patronId, int bookId)`. Must also print how many days overdue the book is. | 4.6 |
| `RenewBook` | `RenewBook(int patronId, int bookId)`. New due date = current due date + loan period. | 4.7 |

We must use these exact names and constructor signatures, because the Javadoc is part of the specification.

### Skeleton facts that affect us
- **Data files already contain data.** `books.txt` has 4 books in `id::title::author::year::` format. `patrons.txt` has 2 patrons in `id::name::phone::` format. `loans.txt` is empty. Our loaders must still read these exact lines.
- **The GUI shows a blank Status column until 4.2 is done,** because `getStatus()` currently returns nothing.
- **There is no Books > Renew menu item.** Feature 8.4 has to add one, which is allowed because it's a new field.
- **Admin > Exit in the GUI calls `System.exit(0)` without saving.** Only the typed `exit` command saves. Feature 6.5 fixes this in practice by saving after every change.
- **The project is set to Java 8** (Eclipse compliance 1.8). Features from Java 9 onwards won't compile: `var`, `List.of()`, records, text blocks and switch expressions.
- **The package to rename is `bcu.cmp5332.librarysystem`.** It becomes `bcu.sundaniel05.librarysystem`; see Open question 2 for why it isn't `Sun-Daniel-05`.
- **Commands marked `*` to try first:** `listbooks`, `addbook`, `loadgui`, `help`, `exit`.

---

## 3. Feature allocation

Review rota: **Ayaan's work is reviewed by Haarisah, Haarisah's by Husray, and Husray's by Ayaan.**

| Feature | Band | Implemented by | Reviewed by | Depends on | Classes it touches | Target date |
|---|---|---|---|---|---|---|
| 4.1 Add patron | 40 | Haarisah | Husray | None | Patron (constructor, getters, setters, `getBooks()`), Library (`addPatron`, `getPatronByID`, `getPatrons`), AddPatron, CommandParser | Thu 10 Dec |
| 4.2 Show book | 40 | Husray | Ayaan | Loan class from 4.5 (for the on-loan details only) | Book (`getDetailsLong`, `getStatus`, `getDueDate`), ShowBook (new), CommandParser | Fri 11 Dec |
| 4.3 Show patron | 40 | Haarisah | Husray | 4.1 (4.5 for the borrowed-books part) | Patron (new `getDetailsLong`), ShowPatron (new), CommandParser | Fri 11 Dec |
| 4.4 List patrons | 40 | Ayaan | Haarisah | 4.1 | ListPatrons (new), CommandParser | Fri 11 Dec |
| 4.5 Borrow | 40 | Ayaan | Haarisah | 4.1 | Loan, Patron (`borrowBook`), BorrowBook (new), CommandParser | Loan class Thu 10, feature Fri 11 Dec |
| 4.6 Return | 40 | Haarisah | Husray | 4.5 | Patron (`returnBook`), ReturnBook (new), CommandParser | Sat 12 Dec |
| 4.7 Renew | 40 | Husray | Ayaan | 4.5 | Patron (`renewBook`), Book (`setDueDate`), RenewBook (new), CommandParser | Sat 12 Dec |
| 4.8 Save and load | 40 | Ayaan | Haarisah | 4.1, 4.5 | PatronDataManager, LoanDataManager, LibraryData | Sun 13 Dec |
| 5.1 Publisher | 50 | Husray | Ayaan | 4.2, 4.8 | Book, AddBook, CommandParser, AddBookWindow, BookDataManager | Mon 14 Dec |
| 5.2 Email | 50 | Haarisah | Husray | 4.3, 4.8 | Patron, AddPatron, CommandParser, PatronDataManager | Mon 14 Dec |
| 5.3 Unit tests | 50 | Ayaan | Haarisah | 5.1, 5.2 | BookTest, PatronTest (new), JUnit on the build path | Tue 15 Dec |
| 6.1 GUI: book click shows patron | 60 | Husray | Ayaan | 4.2, 4.5 | MainWindow (`displayBooks`) | Tue 15 Dec |
| 6.2 GUI: Patrons > View | 60 | Haarisah | Husray | 4.4, 4.5 | MainWindow (`memView`, new `displayPatrons`) | Tue 15 Dec |
| 6.3 GUI: patron click shows books | 60 | Haarisah | Husray | 6.2 | MainWindow (`displayPatrons`) | Wed 16 Dec |
| 6.4 GUI: Patrons > Add form | 60 | Ayaan | Haarisah | 4.1, 5.2 | AddPatronWindow (new), MainWindow (`memAdd`) | Wed 16 Dec |
| 6.5 Auto-save with rollback | 60 | Husray | Ayaan | 4.8 | Command (default method), state-changing commands, Main, LibraryData, Library, CommandRunner (new), GUI windows | Wed 16 Dec |
| 7.1 Soft delete books | 70 | Husray | Ayaan | 4.5, 4.8 | Book (flag), DeleteBook (new), CommandParser, BookDataManager, ListBooks, MainWindow (`displayBooks`) | Thu 17 Dec |
| 7.2 Soft delete patrons | 70 | Haarisah | Husray | 4.5, 4.8, 6.2 | Patron (flag), DeletePatron (new), CommandParser, PatronDataManager, ListPatrons, MainWindow (`displayPatrons`) | Thu 17 Dec |
| 7.3 Borrow limit (default 2) | 70 | Ayaan | Haarisah | 4.5 | Library (limit field and getter), BorrowBook | Wed 16 Dec |
| 7.4 GUI: delete books and patrons | 70 | Ayaan | Haarisah | 6.2, 7.1, 7.2 | MainWindow (`booksDel`, `memDel`) | Fri 18 Dec |
| 7.5 Javadoc for the delete methods | 70 | Haarisah | Husray | 7.1, 7.2 | DeleteBook, DeletePatron, the delete methods in Book and Patron | Fri 18 Dec |
| 8.1 Loan history | 80 | Haarisah | Husray | 4.6, 4.8 | Loan (`returnDate`), Patron (history list, `returnBook`), LoanDataManager, ShowLoanHistory (new), CommandParser | Fri 18 Dec |
| 8.2 GUI: Books > Issue (mouse-only) | 80 | Ayaan | Haarisah | 4.5, 7.3 | IssueBookWindow (new), MainWindow (`booksIssue`) | Sat 19 Dec |
| 8.3 GUI: Books > Return (mouse-only) | 80 | Husray | Ayaan | 4.6 | ReturnBookWindow (new), MainWindow (`booksReturn`) | Fri 18 Dec |
| 8.4 GUI: Books > Renew (mouse-only) | 80 | Husray | Ayaan | 4.7 | RenewBookWindow (new), MainWindow (new `booksRenew` item) | Sat 19 Dec |

### Totals

| | Features | 40 | 50 | 60 | 70 | 80 | GUI features | Large features |
|---|---|---|---|---|---|---|---|---|
| Ayaan | 8 | 4.4, 4.5, 4.8 | 5.3 | 6.4 | 7.3, 7.4 | 8.2 | 6.4, 7.4, 8.2 | 4.5, 4.8 |
| Haarisah | 9 | 4.1, 4.3, 4.6 | 5.2 | 6.2, 6.3 | 7.2, 7.5 | 8.1 | 6.2, 6.3 | 8.1 |
| Husray | 8 | 4.2, 4.7 | 5.1 | 6.1, 6.5 | 7.1 | 8.3, 8.4 | 6.1, 8.3, 8.4 | 6.5 |

### How it was balanced
- **Size scores.** I scored each feature small (1), medium (2) or large (3). The totals are Ayaan 16, Haarisah 17, Husray 16. Haarisah has nine features, but two of them (4.3 and 7.5) are the smallest in the checklist.
- **Every band, every person.** Each of us has at least one feature in every band, at least two GUI features, and at least one large feature, because the viva marks each person individually.
- **Ownership follows the class.** Husray owns `Book` changes (4.2, 4.7, 5.1, 7.1). Haarisah owns `Patron` changes (4.1, 4.3, 5.2, 7.2, 8.1). Ayaan owns borrowing and the data layer (4.5, 4.8, 7.3). This cuts merge conflicts, and each person can explain their class from start to finish.
- **Cross-over on purpose.** Husray builds the Return GUI on top of Haarisah's Return command, and Ayaan's tests cover both Book and Patron. Everyone has to read code they didn't write, which helps in the viva.
- **Coordinator load.** Ayaan carries the two large 40% features plus merging, so he gets no extra small features.

---

## 4. Shared rules

| Rule | Reason |
|---|---|
| **Command pattern for every user action.** Each action is a class in `commands` that implements `Command`. The CLI (typed commands) and the GUI both create and run that same class. GUI windows never change the model directly. | The checklist requires GUI features to use the corresponding Commands, and it means each business rule lives in one place. |
| **The GUI may read the model directly but never changes it.** Tables and popups may call getters such as `getDetailsLong()`. Anything that changes data goes through a Command. | Reading is not a "library operation". This is still to be confirmed with Dr Sun (Open question 4). |
| **Model classes never print.** `Book`, `Patron`, `Loan` and `Library` return values or Strings. Commands print to the console and the GUI shows dialogs. | Separation of concerns: the same model can serve both the CLI and the GUI. |
| **Throw `LibraryException` for anything the user can cause:** an unknown ID, a book already on loan, a book not on loan to that patron, the borrow limit reached, deleting a book that's on loan. | It is the skeleton's agreed error type, and `Main` already catches it and prints the message. |
| **Error messages:** one sentence, a capital letter, a full stop, and the item named in its short form, e.g. `Book #43 is already on loan.` Keep the skeleton's existing messages exactly as they are (e.g. `There is no such book with that ID.`). | Users see consistent output, and the existing behaviour doesn't change. |
| **Commands never catch their own `LibraryException`.** They let it travel up to `Main`, or to the GUI window, which shows it in a `JOptionPane` error dialog like `AddBookWindow` does. | One place handles errors for each interface. |
| **`IllegalArgumentException` only for programmer mistakes,** such as a duplicate ID while loading. This is how the skeleton's `addBook` already works. | It separates bugs from user errors. |
| **Never remove or change the signature of an existing method or constructor.** To add a field, add a new overloaded constructor or a setter. For example, keep `Book(int, String, String, String)` and add `Book(int, String, String, String, String publisher)`. | The checklist forbids removing methods. Changing a signature effectively removes the old one. |
| **Names follow the Javadoc exactly** (`ShowBook`, `BorrowBook`, `ReturnBook`, `RenewBook`, `ListPatrons`, `ShowPatron`). New names: `DeleteBook`, `DeletePatron`, `ShowLoanHistory`, `CommandRunner`, `AddPatronWindow`, `IssueBookWindow`, `ReturnBookWindow`, `RenewBookWindow`. Classes are `PascalCase`, methods and fields `camelCase`, constants `UPPER_SNAKE_CASE`. | The examiner checks our code against the Javadoc. |
| **New classes go in the existing packages:** commands in `commands`, windows in `gui`, model classes in `model`, file handling in `data`, and `CommandRunner` in `main`. Tests go in a new package, `bcu.sundaniel05.librarysystem.test`. | We must not alter the project structure, and adding classes to existing packages is clearly allowed. |
| **New typed commands:** `deletebook <id>`, `deletepatron <id>`, `loanhistory <patronId>`. Each feature adds its own line to `HELP_MESSAGE` in its own pull request. | The help text stays accurate, and the change stays with the feature that needs it. |
| **Javadoc on every new or newly implemented public method and class:** a summary sentence plus `@param`, `@return` and `@throws`. For skeleton methods, copy the description from the provided Javadoc into the code. **Exception:** the delete methods from 7.1 and 7.2 get only a one-line comment, because their full Javadoc is feature 7.5's job. | The marks reward good documentation, and 7.5 needs to be a real, separate piece of work. |
| **File formats are fixed now, whatever order the features are built in.** Fields are always appended at the end, in this order:<br>`books.txt`: `id::title::author::year::publisher::deleted::`<br>`patrons.txt`: `id::name::phone::email::deleted::`<br>`loans.txt`: `patronId::bookId::startDate::dueDate::returnDate::` (dates as `yyyy-MM-dd`; `returnDate` is empty while the loan is active) | Three people edit the same files, so an agreed order prevents clashes. |
| **Loaders accept missing fields at the end of a line.** A missing or empty field gets a default: empty publisher or email, `false` for deleted, empty return date. Read fields by position, and only if `properties.length` is large enough. | The current data files (4-field books, 3-field patrons) must still load after 5.1, 5.2, 7.1, 7.2 and 8.1. |
| **Reject `::` in any text the user types,** with `LibraryException("Text cannot contain '::'.")`. | It's the separator, and a title containing it would corrupt the file. |
| **`Library.getBooks()` and `getPatrons()` return every item, deleted ones included. Views and commands hide deleted items themselves.** | The data managers save whatever `getBooks()` returns. If it hid deleted books, saving would wipe them from the file, which breaks 7.1. |
| **JUnit 5 for unit tests,** added in Eclipse via Build Path > Add Libraries > JUnit 5. Tests must not read or write the real `resources/data` files. | JUnit 5 runs on Java 8, and writing to the real files would wreck our data. |
| **Java 8 only:** no `var`, `List.of()`, records, text blocks or switch expressions. | The project's compliance is 1.8, and the examiner's setup may match it. |

---

## 5. Build order and timeline

### Build order
1. **Setup (Wed 9 Dec):** repository, package rename, everyone imports the project and runs the `*` commands.
2. **Foundations (Thu 10 Dec), in parallel:** the core of `Patron` and `Library`'s patron methods (Haarisah, part of 4.1), the `Loan` class (Ayaan, part of 4.5), and `Book.getStatus()`, `getDueDate()` and the book-only part of `getDetailsLong()` (Husray, part of 4.2). Each is merged as a **small first pull request** so the others are unblocked.
3. **40% band:** 4.1, then 4.3, 4.4 and 4.5 in parallel, then 4.2 (loan part), 4.6 and 4.7 in parallel, then 4.8.
4. **50%:** 5.1 and 5.2 in parallel, then 5.3.
5. **60%:** 6.1, 6.2 and 6.5 in parallel, then 6.3 and 6.4.
6. **70%:** 7.3 (any time after 4.5), then 7.1 and 7.2 in parallel, then 7.4 and 7.5.
7. **80%:** 8.1 and 8.3 in parallel, then 8.2 and 8.4.
8. **Freeze (Sat 19 Dec evening):** full manual test, checklist filled in, final merge.

### Per-person timeline

| Date | Ayaan | Haarisah | Husray |
|---|---|---|---|
| Wed 9 Dec | Create the repository, rename the package, push, invite both | Accept the invite, import into Eclipse, run the `*` commands | Accept the invite, import into Eclipse, run the `*` commands |
| Thu 10 Dec | `Loan` class (PR 1 of 4.5) | 4.1 core (PR 1), then the AddPatron command | 4.2 book-only details and status |
| Fri 11 Dec | 4.5 Borrow, 4.4 List patrons. Review 4.2. | 4.3 Show patron. Review 4.4 and 4.5. | 4.2 loan details. Review 4.1 and 4.3. |
| Sat 12 Dec | Start 4.8 | 4.6 Return | 4.7 Renew |
| Sun 13 Dec | Finish 4.8. **40% band complete.** | Review 4.8 | Review 4.6 |
| Mon 14 Dec | Set up JUnit, draft the tests | 5.2 Email | 5.1 Publisher |
| Tue 15 Dec | 5.3 Unit tests | 6.2 Patrons view | 6.1 Book click popup. Start 6.5. |
| Wed 16 Dec | 6.4 Add patron form, 7.3 Borrow limit | 6.3 Patron books popup | 6.5 Auto-save and rollback. **60% band complete.** |
| Thu 17 Dec | Reviews | 7.2 Soft delete patrons | 7.1 Soft delete books |
| Fri 18 Dec | 7.4 GUI delete. **70% band complete.** | 7.5 Javadoc, 8.1 Loan history | 8.3 Return GUI |
| Sat 19 Dec | 8.2 Issue GUI. Final merge, full test run, freeze. **80% band complete.** | Reviews, full test run | 8.4 Renew GUI, full test run |
| 20 Dec to 10 Jan | Viva prep only. Bug fixes only, each through a pull request. Two mock vivas on Teams (suggested: Sun 3 Jan and Thu 7 Jan). | Same | Same |

**Assumption:** this timeline needs about 2 to 3 focused hours per person per day, reviews included. Nobody has confirmed their hours (Open question 9), and Ayaan's KFC shifts have to fit around it.

### Dropping work if we run late
**The target is the full 80% band by Sat 19 Dec, and nothing below is planned to be dropped.** This list is a last resort, only if the official submission deadline (Open question 1) arrives before everything is done. It is ordered this way because an 80% feature isn't marked unless every feature below it is complete.
1. **Drop all of 8.x first,** as a block, if any 4.x to 7.x feature is at risk. 80% features aren't marked unless everything below them is complete, so finishing 7.x matters more than starting 8.x.
2. **Next, drop 7.4 and 7.5.** 70% still needs at least two features complete from 60%, which we'll have.
3. **Next, drop 6.3 and 6.4.**
4. **Never drop 4.1 to 4.6.** They are "the first six features" the checklist says must be done before anything else counts. 4.7 and 4.8 are only dropped if 40% itself is in danger.
5. **Because marks are individual, a dropped feature costs its owner.** If someone is behind, their reviewer pairs with them to explain and debug, but the owner types the code. The owner has to be able to explain it in the viva.

---

## 6. Git and IDE workflow

Terms: **Git** tracks every change to the code. **GitHub** hosts our shared copy (the **repository**). A **branch** is a separate line of work. A **pull request** (PR) asks for a branch to be merged into `main` and is where the review happens.

### IDE: use Eclipse for the demo, VS Code only for editing
- **Recommendation: all three use Eclipse.** The checklist says "import to Eclipse", the project files (`.project`, `.classpath`, `.settings`) are Eclipse's, and the viva will most likely run whatever we hand in.
- **If Ayaan uses VS Code** (with Microsoft's "Extension Pack for Java", which reads Eclipse's `.classpath`), he must run the project and its tests in Eclipse before opening each pull request. He must also never commit VS Code's `.vscode/` folder or any change to `.classpath` that VS Code makes. Two IDEs means two places for setup problems, so if he's unsure, use Eclipse.
- **Install the same JDK** (the Java Development Kit, used to compile and run Java) on all three machines. Leave the project's compliance at 1.8.

### Repository
- **Layout:** the Eclipse project sits in its own folder, `InteractiveLibrarySystem_dist/`, exactly as it comes in the skeleton zip. The plan, the to-do lists, the tracker, the checklist and the provided zips sit in `design_docs/`. Keeping them apart means the project folder can be zipped for submission without our planning documents inside it.
- **Make the repository private,** because this is assessed coursework. Ayaan owns it and adds Haarisah and Husray as collaborators.
- **Protect `main`.** In Settings > Branches, add a rule for `main`: "Require a pull request before merging" with 1 required approval.
- **This protection needs GitHub Pro on a private repository; GitHub Free only allows it on public ones.** Ayaan can get Pro through the GitHub Student Developer Pack. If that isn't possible, the rule becomes an agreement: nobody pushes to `main`, and only Ayaan merges.
- **Day 1, before anyone branches:** Ayaan imports the skeleton, renames the package in Eclipse (right-click the package > Refactor > Rename), commits and pushes. Doing this first stops every branch from conflicting over the rename.

### `.gitignore`
```
bin/
.metadata/
*.class
.vscode/
.DS_Store
Thumbs.db
```
Commit `.project`, `.classpath` and `.settings/`, because they are part of the project structure.

### Every work session
1. `git checkout main` then `git pull`.
2. `git checkout -b <name>-<feature>-<short>`, e.g. `ayaan-4.5-borrow`, `haarisah-6.2-patrons-view`, `husray-6.5-autosave`.
3. Make small commits with clear messages, e.g. `4.5: add Loan constructor and getters`.
4. Before pushing, run `git restore resources/data`. Running the program rewrites the data files, and those changes shouldn't be committed unless your feature changes the file format.
5. `git pull origin main` into your branch, fix any conflicts, and re-test.
6. Push the branch and open a PR titled `4.5 Borrow (Ayaan) - reviewer: Haarisah`. Assign the named reviewer.
7. **The reviewer** pulls the branch, runs the manual tests from section 8, reads every changed line, and leaves at least one specific comment before approving. **This PR is our evidence for the "Reviewed by" column.**
8. Ayaan merges once approved. For Ayaan's own PRs, Haarisah approves and then Ayaan merges.

### Avoiding merge conflicts in shared files

| Shared file | Who edits which part |
|---|---|
| `CommandParser` | Each feature adds only its own `if` branch. Don't reformat or reorder anything else. |
| `Command.HELP_MESSAGE` | Each feature adds only its own line. |
| `MainWindow` | Each menu branch has one owner: `memView` Haarisah (6.2), `memAdd` Ayaan (6.4), `booksDel` and `memDel` Ayaan (7.4), `booksIssue` Ayaan (8.2), `booksReturn` Husray (8.3), the new `booksRenew` Husray (8.4). `displayBooks()` belongs to Husray (6.1, 7.1); `displayPatrons()` belongs to Haarisah (6.2, 6.3, 7.2). For 7.4, `displayBooks()` and `displayPatrons()` keep a field listing which object each visible row shows, so a selected row maps to the right ID even after deleted rows are hidden. |
| `Patron` | Haarisah owns it. Ayaan edits only `borrowBook()` (4.5) and Husray only `renewBook()` (4.7). |
| `Book` | Husray owns it. Nobody else edits it. |
| `Library` | Haarisah adds the patron methods (4.1), Ayaan adds the limit (7.3), and Husray adds the rollback helper (6.5). |
| Data managers | Ayaan writes Patron and Loan (4.8). The 5.x, 7.x and 8.1 owners only append their field at the end, in the order in section 4. |

Also: **merge at least once a day,** keep each pull request to one feature, and post in the group chat before editing someone else's part of a file.

---

## 7. Definition of done (every feature)

A feature is done only when **all** of these are true:
- [ ] It works from the command line, and from the GUI if the feature is a GUI one.
- [ ] Errors give a clear `LibraryException` message and never crash the program (no stack trace in the console).
- [ ] Data survives `exit` and a restart, and older-format lines still load.
- [ ] Javadoc is written for every new or implemented method (except the delete methods, which are 7.5's).
- [ ] Unit tests are written where required (5.3).
- [ ] Every item in its section 8 manual test passes.
- [ ] The named reviewer has approved it in a pull request.
- [ ] It's merged into `main`, and `main` still runs.
- [ ] The implementer can explain it to the others in two minutes without notes.

---

## 8. Testing plan

### Unit tests (5.3, Ayaan)
A **unit test** is a small piece of code that checks one method gives the expected result. **JUnit** is the Java tool that runs unit tests. An **assertion** is the check inside a test.

| Test class | Test | What it asserts |
|---|---|---|
| `BookTest` | publisher via constructor | `new Book(1, "T", "A", "2000", "Penguin").getPublisher()` returns `"Penguin"` |
| `BookTest` | publisher setter | `setPublisher("X")` changes `getPublisher()` |
| `BookTest` | old constructor still works | the 4-argument constructor gives an empty (not null) publisher |
| `BookTest` | long details include publisher | `getDetailsLong()` contains `"Publisher: Penguin"` |
| `PatronTest` | email via constructor | `getEmail()` returns the email passed in |
| `PatronTest` | email setter | `setEmail()` changes `getEmail()` |
| `PatronTest` | old constructor still works | the 3-argument constructor gives an empty email |
| `PatronTest` | details include email | `getDetailsLong()` contains the email |
| `PatronTest` (extra) | borrow and return | after borrowing, `getBooks()` contains the book and `book.isOnLoan()` is true; after returning, both are reversed |
| `PatronTest` (extra) | borrowing a book on loan throws | `assertThrows(LibraryException.class, ...)` |

### Manual test checklist (the reviewer runs these before approving)

| Feature | Normal case | Error cases |
|---|---|---|
| 4.1 | `addpatron` adds patron #3 | name containing `::`; empty name |
| 4.2 | `showbook 43` shows the details; on loan, it shows the patron and due date | `showbook 999`; `showbook abc` |
| 4.3 | `showpatron 1` shows the details and the books on loan | `showpatron 999` |
| 4.4 | `listpatrons` shows all patrons and a count | no patrons (empty file) |
| 4.5 | `borrow 1 15` gives the due date (today + 7) | book already on loan; book 999; patron 999; `borrow 1` (missing ID) |
| 4.6 | `return 1 15` makes the book Available and removes it from the patron | returning a book that isn't on loan; returning a book loaned to another patron; overdue message (test by editing the due date in `loans.txt`) |
| 4.7 | `renew 1 15` moves the due date 7 days on from the old due date | renewing a book that isn't on loan; renewing a book loaned to someone else |
| 4.8 | `exit`, restart: books, patrons and loans are all back, and loans are linked to both sides | the original 4-field and 3-field files load; a non-numeric ID in a file gives a clear error |
| 5.1 | `addbook` asks for a publisher; it survives a restart | an old book line has no publisher |
| 5.2 | `addpatron` asks for an email; it survives a restart | an old patron line has no email |
| 5.3 | all tests pass in Eclipse (green bar) | a deliberately broken getter makes a test fail |
| 6.1 | clicking a book on loan opens a popup with the patron | clicking an available book shows nothing or "Available" |
| 6.2 | Patrons > View shows every patron with their loan count | no patrons |
| 6.3 | clicking a patron with loans opens their books | a patron with no loans |
| 6.4 | the form adds a patron and the view refreshes | empty fields; Cancel adds nothing |
| 6.5 | `borrow` saves immediately (check `loans.txt` without exiting) | make `loans.txt` read-only, then `borrow`: an error message appears, `showbook` shows the book still Available, and the files are unchanged. Repeat from the GUI. |
| 7.1 | `deletebook 23`: the book disappears from `listbooks` and the GUI, but stays in `books.txt` with `true` | deleting a book on loan; deleting it twice; borrowing a deleted book |
| 7.2 | `deletepatron 2`: same checks as 7.1 | a patron with loans; borrowing as a deleted patron |
| 7.3 | the third borrow by the same patron is refused | the limit still applies through the GUI (8.2) |
| 7.4 | select a row, then Delete, then Yes, and it's gone | nothing selected; a book on loan; No cancels |
| 7.5 | Project > Generate Javadoc shows the delete methods with params and throws | none |
| 8.1 | `loanhistory 1` lists past (returned) and current loans | a patron with no history; patron 999; history survives a restart |
| 8.2 | issue a book using only dropdowns and buttons | no available books; patron at the limit; no keyboard needed at any point |
| 8.3 | return using only the mouse | no books on loan |
| 8.4 | renew using only the mouse | no books on loan |

**Full regression run** (re-testing everything, Sat 19 Dec): all three of us run the whole table above on `main`, starting from the original skeleton data files.

---

## 9. Viva preparation

The viva marks each of you on **your own features and the ones you reviewed**. Being unable to explain your own code can mean a **NIL mark**. Top marks need a strong explanation of **OO design choices**: say *why*, not just *what*.

### Ayaan

| Feature | OO concepts | Likely question | Answer outline |
|---|---|---|---|
| 4.4 | Command pattern, polymorphism, unmodifiable list | Why is ListPatrons its own class? | Every action implements `Command`, so `Main` runs any command the same way without knowing which one it is. That's polymorphism. Adding an action means adding a class, not editing a big `if` block in `Main`. |
| 4.5 | Association, encapsulation, exceptions | Why does `Loan` hold references to `Book` and `Patron`, not just IDs? | A reference lets us go straight from a book to its borrower (`book.getLoan().getPatron()`) without searching the library. It also keeps one loan object shared by both sides, so it can't get out of sync. |
| 4.5 | Responsibility | Where is the "already on loan" check, and why there? | In `Patron.borrowBook()`, because the model owns the rules. Then the CLI and GUI both get the check for free through `BorrowBook`. |
| 4.8 | Interfaces, polymorphism, ordering | Why one DataManager per file, behind an interface? | `LibraryData` loops over a list of `DataManager`s, so adding a file means adding a class, not changing the loop. Loans load last because a loan needs its book and patron to already exist. |
| 4.8 | Backward compatibility | How do old files still load? | Fields are read by position, and missing trailing fields get defaults, so a 3-field patron line still works after email was added. |
| 5.3 | Unit testing | What do your tests prove, and why not test against the real files? | They prove the publisher and email getters, setters and constructors work, and that the old constructors still behave. Tests that touched `resources/data` would overwrite our real data and would depend on the files' state. |
| 6.4 | Command pattern in the GUI | How does the form add a patron? | It reads the fields, creates `AddPatron` and calls `execute` with the window's library, exactly like `AddBookWindow`. All validation happens in the command, so the CLI and GUI behave the same. |
| 7.3 | Encapsulation, single source of truth | Where's the limit and why? | It's a field in `Library` next to `loanPeriod`, with a getter, and it's checked in `BorrowBook`. Loading from file uses `addBook`, not `BorrowBook`, so existing loans always load. |
| 7.4 | Separation of concerns | Why not just set the flag from the GUI? | The GUI only gathers the selection. `DeleteBook` enforces "not on loan" and handles saving. Bypassing it would duplicate rules and skip 6.5's auto-save. |
| 8.2 | GUI design, reuse | How is it mouse-only? | Dropdowns list available books and active patrons, and a button runs `BorrowBook`. There's no text box anywhere, so no typing is possible. |

**What to say about the features you reviewed (Husray's 4.2, 4.7, 5.1, 6.1, 6.5, 7.1, 8.3, 8.4):** what you checked (the section 7 list and the section 8 tests), at least one change you asked for, and how 6.5's rollback works. 6.5 is the most likely to be probed.

### Haarisah

| Feature | OO concepts | Likely question | Answer outline |
|---|---|---|---|
| 4.1 | Constructor, encapsulation, `TreeMap` | How do IDs work, and can they clash? | The new ID is the last patron's ID + 1. The `TreeMap` keeps patrons sorted, so the last is the highest. Soft-deleted patrons stay in the map, so their IDs are never reused. |
| 4.1 | Encapsulation | Why does `getBooks()` return an unmodifiable list? | So other classes can read the list but can't add or remove books without going through `borrowBook` or `returnBook`, which keep the loan and book in sync. |
| 4.3 | Responsibility | Why does `Patron` build its own details string? | The object that owns the data formats it. `ShowPatron` and the GUI reuse the same method, so the output is consistent. |
| 4.6 | Consistency of a two-way link | What changes on return, and why both sides? | The book leaves the patron's list and the book's loan is cleared. Missing either leaves the system inconsistent, e.g. a book that's "Available" but still in someone's list. Overdue days are `ChronoUnit.DAYS.between(dueDate, today)`. |
| 5.2 | Overloading | Why add a constructor rather than change the old one? | We may not remove existing methods. Overloading adds the email version and keeps the original working. |
| 6.2 | GUI, `JTable` | How is the patrons table built? | `displayPatrons()` turns each active patron into a row, with name, phone, email and `getBooks().size()` as the loan count, and puts the table in the window. |
| 6.3 | Event listeners | How does a click become a patron? | A mouse listener on the table reads the selected row. A list kept alongside the rows maps that row to the patron, and a popup shows the details of each book. |
| 7.2 | Soft delete | Why a flag instead of removing the patron? | Removing would lose history and could break loans that refer to the patron. A flag keeps the record and the file intact, and views simply hide it. A patron with loans can't be deleted, because books would end up on loan to nobody. |
| 7.5 | Documentation | What makes good Javadoc? | A summary of what the method does, each `@param`, what `@return` gives back, and when `@throws` happens. It's checked by generating the HTML and reading it. |
| 8.1 | Reuse of `Loan`, persistence | How is history stored? | A returned loan gets a `returnDate` and moves into the patron's history list. Saved loans use the same `loans.txt`; an empty return date means the loan is still active. Reusing `Loan` avoids a near-duplicate class. |

**What to say about the features you reviewed (Ayaan's 4.4, 4.5, 4.8, 5.3, 6.4, 7.3, 7.4, 8.2):** focus on 4.5 (the Loan references) and 4.8 (load order), because your own 4.6 and 8.1 depend on both.

### Husray

| Feature | OO concepts | Likely question | Answer outline |
|---|---|---|---|
| 4.2 | Responsibility | Why does `Book` work out its own status? | It already knows whether it has a loan (`isOnLoan()`), so it is the right place. Callers don't repeat that logic. |
| 4.7 | Exceptions, delegation | How does renew work? | The new due date is the current due date + `loanPeriod`. `Patron.renewBook()` first checks the book is in that patron's list, then calls `book.setDueDate()`, which throws if the book isn't on loan. |
| 5.1 | Overloading, compatibility | What happens to old books with no publisher? | The 4-field line loads with an empty publisher, because the loader reads by position and defaults the missing field. |
| 6.1 | Event listeners, read-only access | Does this popup use a Command? | It only reads (`book.getLoan().getPatron()`), so it changes nothing. Every change in the GUI goes through Commands, as the checklist requires. |
| 6.5 | Rollback, default interface method | How does rollback work? | After a state-changing command, `CommandRunner` checks every file is writable, then saves. If saving fails, the files still hold the previous state, so it reloads the library from them and tells the user. `Command` has a `default` method, `changesState()`, which is false unless a command overrides it, so only changing commands trigger a save. |
| 6.5 | Testing | How did you prove it? | I set `loans.txt` to read-only, borrowed a book, got the error, and `showbook` still said Available. I did it from both the CLI and the GUI. |
| 7.1 | Soft delete, data integrity | Why must `getBooks()` still return deleted books? | The data manager saves whatever `getBooks()` returns. Hiding deleted books there would erase them from the file, which the checklist forbids. Views and commands filter instead. |
| 8.3 / 8.4 | Reuse, mouse-only | Why not write new return or renew logic for the GUI? | The windows only collect choices from dropdowns and call `ReturnBook` or `RenewBook`. The rules live once, in the model and commands. |

**What to say about the features you reviewed (Haarisah's 4.1, 4.3, 4.6, 5.2, 6.2, 6.3, 7.2, 7.5, 8.1):** focus on 4.6 and 8.1, because your 8.3 calls her Return logic.

### Questions any of us could get
- **What is encapsulation and where do we use it?** Private fields, public getters, and unmodifiable lists from `getBooks()` and `getPatrons()`.
- **What is the Command pattern and why use it?** Each action is an object with `execute()`. The CLI and GUI share them, and new actions don't touch `Main`.
- **Why is `LibraryException` a checked exception?** The compiler forces every caller to deal with user errors, so they can't be forgotten.
- **Walk me through `borrow 1 15` from typing to saving.** Know the whole path: `Main`, then `CommandParser`, then `BorrowBook`, then `Library` lookups, then `Patron.borrowBook`, then `Loan`, then `CommandRunner` saving.

---

## 10. Submission checklist

### Our completed feature table (copy this into each person's checklist)

| Feature | Implemented by | Reviewed by | Viva Comment |
|---|---|---|---|
| 4.1 | Haarisah Hussain | Hussain Mansour | *(leave empty)* |
| 4.2 | Hussain Mansour | Ayaan Ahmed | |
| 4.3 | Haarisah Hussain | Hussain Mansour | |
| 4.4 | Ayaan Ahmed | Haarisah Hussain | |
| 4.5 | Ayaan Ahmed | Haarisah Hussain | |
| 4.6 | Haarisah Hussain | Hussain Mansour | |
| 4.7 | Hussain Mansour | Ayaan Ahmed | |
| 4.8 | Ayaan Ahmed | Haarisah Hussain | |
| 5.1 | Hussain Mansour | Ayaan Ahmed | |
| 5.2 | Haarisah Hussain | Hussain Mansour | |
| 5.3 | Ayaan Ahmed | Haarisah Hussain | |
| 6.1 | Hussain Mansour | Ayaan Ahmed | |
| 6.2 | Haarisah Hussain | Hussain Mansour | |
| 6.3 | Haarisah Hussain | Hussain Mansour | |
| 6.4 | Ayaan Ahmed | Haarisah Hussain | |
| 6.5 | Hussain Mansour | Ayaan Ahmed | |
| 7.1 | Hussain Mansour | Ayaan Ahmed | |
| 7.2 | Haarisah Hussain | Hussain Mansour | |
| 7.3 | Ayaan Ahmed | Haarisah Hussain | |
| 7.4 | Ayaan Ahmed | Haarisah Hussain | |
| 7.5 | Haarisah Hussain | Hussain Mansour | |
| 8.1 | Haarisah Hussain | Hussain Mansour | |
| 8.2 | Ayaan Ahmed | Haarisah Hussain | |
| 8.3 | Hussain Mansour | Ayaan Ahmed | |
| 8.4 | Hussain Mansour | Ayaan Ahmed | |

Only fill in a row once that feature is merged and passes section 8. A dropped feature stays blank.

### Requirements from the checklist file
- [ ] Each person fills in **Student Name** and **Student Number** on their own copy. "Course and Year" (2026-2027), the module code, the title, the leader and the assessment item are already filled in.
- [ ] **One name only** in each "Implemented by" and "Reviewed by" cell.
- [ ] **"Viva Comment" left empty.**
- [ ] Prerequisites done: the project imported into Eclipse, the `*` commands tried, and the package renamed from `cmp5332` to our group name.
- [ ] The provided skeleton and Javadoc were used. No existing method was removed, and the class and project structure is unchanged.
- [ ] All six of 4.1 to 4.6 are complete.
- [ ] All GUI features use their Commands. All 8.x GUI actions are mouse-only.
- [ ] Javadoc written for the new delete methods (7.5).

### Not covered by the file (see Open questions)
- How and where we submit (a zip of the Eclipse project, Moodle, a GitHub link), and the official deadline.

---

## 11. Risks

| Risk | Likelihood | Impact | What we do |
|---|---|---|---|
| Someone falls behind on a 40% feature (4.1 to 4.6) | Medium | Very high: nothing above 40% counts | The 40% band is due Sun 13 Dec, leaving a week of slack. A daily check-in on WhatsApp. The reviewer pairs with the owner, who still types the code. |
| 4.1 or `Loan` is late and blocks everyone | Medium | High | Both are split into a small first PR merged on Thu 10 Dec |
| Merge conflicts in `CommandParser`, `MainWindow`, `Patron` | High | Medium | The ownership table in section 6, merging daily, one feature per PR, pulling `main` before each session |
| Someone can't explain their own code | Medium | Very high (possible NIL mark) | The section 7 "explain it in two minutes" rule, two mock vivas, and nobody merges code they didn't write themselves |
| The 11-day schedule slips and the 80% band isn't done by 19 Dec | High | High | Every band has a fixed finish date (40% Sun 13, 50% Tue 15, 60% Wed 16, 70% Fri 18, 80% Sat 19), so a slip shows up within a day. Whoever is ahead takes over reviews, which frees the person who is behind to code. The drop order in section 5 is used only if the official deadline forces it. |
| 6.5 rollback is harder than expected | Medium | Medium | Husray starts it on Tue 15 Dec, a day early. Ayaan reviews the design before the code. |
| VS Code and Eclipse disagree (classpath, JUnit) | Medium | Medium | Eclipse is the reference. Every PR is tested in Eclipse before review. |
| Data files committed with test data | High | Low | `git restore resources/data` before each commit, and the reviewer checks the PR's changed-file list |
| Christmas or work commitments clash with the freeze | Medium | High | Everyone confirms their availability for 10 to 19 Dec in the group chat by Thu 10 Dec |
| Coursework copied by other students from our repository | Low | High (academic misconduct) | Keep the repository private, with only the three of us as collaborators |

---

## 12. Glossary

| Term | Plain English |
|---|---|
| **Assertion** | A line in a test that says "this must be true", e.g. that a getter returns "Penguin". |
| **Association** | One object holding a reference to another, like `Loan` holding its `Book` and `Patron`. |
| **Branch** | A separate copy of the code where you work on one feature without affecting anyone else. |
| **Checked exception** | An error type the compiler forces you to handle or pass on. `LibraryException` is one. |
| **Class** | A blueprint for objects. `Book` describes what every book has and can do. |
| **CLI (command line interface)** | Using the program by typing commands such as `borrow 1 15`. |
| **Code freeze** | The point after which no new features are added, only fixes. |
| **Command pattern** | A design where each user action is its own object with an `execute()` method, so anything can run any action the same way. |
| **Commit** | A saved snapshot of your changes in Git, with a message. |
| **Compliance level** | The Java version the project is checked against (1.8 here), which limits which language features you can use. |
| **Constructor** | The special method that creates an object, e.g. `new Patron(3, "Ali", "0712...")`. |
| **Default method** | A method in an interface that already has a body, so classes only override it if they need to. |
| **Eclipse / VS Code** | Programs for writing and running code (IDEs). |
| **Encapsulation** | Keeping an object's data private and only allowing changes through its own methods. |
| **Exception** | An object that signals something went wrong and jumps out of the normal flow until it's handled. |
| **Field** | A variable that belongs to an object, e.g. a book's `title`. |
| **Flag** | A true/false field that marks a state, e.g. `deleted`. |
| **Getter / setter** | Methods that read (`getTitle()`) or change (`setTitle()`) a private field. |
| **Git / GitHub** | Git tracks changes to code. GitHub stores the shared copy online. |
| **`.gitignore`** | A file listing what Git should never track, like compiled `.class` files. |
| **GUI** | Graphical user interface: windows, menus and buttons. |
| **IDE** | Integrated development environment: an editor that also compiles, runs and debugs code. |
| **Interface** | A contract listing methods a class must provide, e.g. `Command` requires `execute()`. |
| **Javadoc** | Specially formatted comments (`/** ... */`) that generate HTML documentation. |
| **JDK** | Java Development Kit: the software that compiles and runs Java. |
| **`JOptionPane` / `JTable` / `JComboBox`** | Swing parts: a popup dialog, a table, and a dropdown list. |
| **JUnit** | The standard Java tool for writing and running unit tests. |
| **Listener** | Code that waits for an event, like a click, and runs when it happens. |
| **`LocalDate`** | Java's type for a calendar date without a time. |
| **Merge** | Combining a branch's changes into another branch, usually `main`. |
| **Merge conflict** | When two people changed the same lines, so Git needs a person to pick the right version. |
| **Method** | A function that belongs to a class. |
| **Model** | The classes that represent the real data (`Book`, `Patron`, `Loan`, `Library`). |
| **Overloading** | Two methods or constructors with the same name but different parameters. |
| **Package** | A folder-like group of related classes, e.g. `...librarysystem.model`. |
| **Parse** | Turn text into a value, e.g. `"15"` into the number 15. |
| **Polymorphism** | Treating different classes through a shared type, e.g. running any `Command` without knowing which one it is. |
| **Protected branch** | A GitHub setting that stops direct pushes to a branch and requires an approved pull request. |
| **Pull / push** | Download others' changes from GitHub / upload yours. |
| **Pull request (PR)** | A request to merge your branch, where the reviewer reads, tests and approves it. |
| **Refactor** | Change code's structure or names without changing what it does, e.g. renaming the package. |
| **Reference** | A link to an object, letting one object reach another directly. |
| **Regression test** | Re-testing everything to make sure new changes didn't break old features. |
| **Repository (repo)** | The project folder tracked by Git, plus its full history. |
| **Rollback** | Undoing changes so the system returns to the state before a failed operation. |
| **Separator** | The `::` marker between fields on one line of a data file. |
| **Soft delete** | Marking an item as deleted with a flag instead of removing it. |
| **Static** | Belonging to the class itself rather than to one object, e.g. `LibraryData.load()`. |
| **Swing** | Java's built-in toolkit for building GUIs. |
| **TODO** | A placeholder comment marking code still to be written. |
| **`TreeMap`** | A collection of key-value pairs kept sorted by key. Here the key is the ID. |
| **Unit test** | A small automatic check that one method behaves correctly. |
| **Unmodifiable list** | A list others can read but not change. |

---

## Open questions

1. **Official submission deadline and method.** None of the five files states one. 19 December is our own target. Check Moodle or ask Dr Sun this week, because it may fall before the viva and change the timeline.
2. **Package name.** The checklist says to rename `cmp5332` to the group number (e.g. "Sun-01"), but hyphens aren't allowed in Java package names. This plan uses `sundaniel05`; confirm the expected spelling with Dr Sun or your tutor.
3. **Scope of the mouse-only rule.** The 80% band says *all* GUI operations must be mouse-only with no text entry. That conflicts with 6.4's Add Patron form and the existing Add Book form. Does it apply only to 8.1 to 8.4?
4. **Read-only GUI views.** Must popups that only *display* data (6.1, 6.2, 6.3) also go through Commands, or only operations that change data?
5. **`loans.txt` format.** The Javadoc doesn't define it. We use `patronId::bookId::startDate::dueDate::returnDate::`. Confirm it's acceptable.
6. **Where tests live.** Would a separate `test` source folder count as changing the project structure? The plan puts tests in a new package inside `src` to be safe. Is JUnit 5 acceptable?
7. **Checklist copies.** If each person submits their own checklist, does each copy show the whole group's feature table or only that person's rows?
8. **Viva format.** The Daniel schedule gives only the date and time (Mon 11 Jan 2027, 12:15). It doesn't say whether the viva is online or on campus. A 45-minute slot is *inferred* from the 11:30, 12:15 and 13:00 slot times, not stated.
9. **Weekly hours.** Nobody has confirmed their availability. The timeline assumes 2 to 3 hours per person per day from 10 to 19 December.
10. **Java version used by the examiner.** The project targets Java 8. Confirm the examiner's JDK so nothing we use fails to compile.
11. **Review evidence.** Is a GitHub pull request approval acceptable evidence for "Reviewed by", and do we need to submit the repository link?
12. **GUI Admin > Exit.** The skeleton's GUI exit doesn't save. Is that expected to be fixed (6.5 covers it in practice)?
13. **Loan history scope (8.1).** Should the history include current loans as well as returned ones? The plan shows both.

---

Source for the GitHub branch protection point: [GitHub Docs: About protected branches](https://docs.github.com/en/repositories/configuring-branches-and-merges-in-your-repository/managing-protected-branches/about-protected-branches)
