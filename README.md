# oop-java-project

Interactive Library System: a Java command-line and Swing application for managing books, patrons and loans (CMP5332 Object-Oriented Programming group assessment, group Sun-Daniel-05).

## Setup

Needs Eclipse and a JDK (any version from 8 upwards). The project is set to Java 8 compliance, so don't change that.

1. Clone the repository:
   ```
   git clone <repo URL>
   ```
2. In Eclipse: **File > Import > General > Existing Projects into Workspace**. Choose the cloned folder as the root directory. Tick `InteractiveLibrarySystem_dist` and click Finish. Leave "Copy projects into workspace" **unticked**, so Eclipse works on the Git copy.
3. Run `src/bcu/sundaniel05/librarysystem/main/Main.java` (right-click > Run As > Java Application).
4. Try the commands marked `*` in the help text: `help`, `listbooks`, `addbook`, `loadgui`, `exit`.

The program reads and writes `InteractiveLibrarySystem_dist/resources/data/books.txt`, `patrons.txt` and `loans.txt`. Running it changes these files, so run `git restore InteractiveLibrarySystem_dist/resources/data` before you commit, unless your feature changes the file format.

## Project structure

```
InteractiveLibrarySystem_dist/     the Eclipse project, as provided (submit this folder)
  src/bcu/sundaniel05/librarysystem/
    main/       Main, CommandParser, LibraryException          (shared: Ayaan merges)
    commands/   one class per user action (Command pattern)    (each feature adds its own)
    model/      Book (Husray), Patron (Haarisah), Loan and Library (Ayaan)
    data/       BookDataManager (Husray), PatronDataManager and LoanDataManager (Ayaan)
    gui/        MainWindow (shared, see plan section 6) and one window per GUI feature
  resources/data/   books.txt, patrons.txt, loans.txt
design_docs/
  CMP5332_Group_Plan.md               the full plan: allocation, rules, timeline, viva prep
  TEAM_TODO.md                        each person's tasks and dates
  progress_tracker.md                 what is done and what is left
  CMP5332_Assessment_Checklist.md     the marking checklist (features 4.1 to 8.4)
  javadoc/                            the provided Javadoc (open index.html)
  provided/                           the original skeleton and Javadoc zips
```

## Who does what

| Person | Features they implement | Reviews the work of |
|---|---|---|
| Ayaan Ahmed | 4.4, 4.5, 4.8, 5.3, 6.4, 7.3, 7.4, 8.2 | Husray |
| Haarisah Hussain | 4.1, 4.3, 4.6, 5.2, 6.2, 6.3, 7.2, 7.5, 8.1 | Ayaan |
| Hussain Mansour (Husray) | 4.2, 4.7, 5.1, 6.1, 6.5, 7.1, 8.3, 8.4 | Haarisah |

The full table, with dependencies and dates, is in section 3 of `design_docs/CMP5332_Group_Plan.md`.

## Key dates

| Date | Milestone |
|---|---|
| Sun 13 Dec | 40% band complete (4.1 to 4.8) |
| Tue 15 Dec | 50% band complete (5.1 to 5.3) |
| Wed 16 Dec | 60% band complete (6.1 to 6.5) |
| Fri 18 Dec | 70% band complete (7.1 to 7.5) |
| Sat 19 Dec | 80% band complete (8.1 to 8.4), code freeze |
| Mon 11 Jan 2027, 12:15 | Viva (all three together) |

## How we work

- **Nobody pushes to `main`.** Make one branch per feature, named `<name>-<feature>-<short>`, e.g. `ayaan-4.5-borrow`.
- **Open a pull request and assign your reviewer.** The reviewer runs the manual tests in plan section 8 and approves. Ayaan then merges. The approved pull request is our evidence for the "Reviewed by" column.
- **Run `git pull` on `main` before every session,** and merge `main` into your branch before opening a pull request.
- **Read plan section 4 (shared rules) before you write any code.** It covers the Command pattern, `LibraryException` messages, Javadoc and the data file formats.
