# To-do lists for the team

**Written:** Wed 9 Dec 2026, from the group plan (`CMP5332_Group_Plan.md`) and the assessment checklist.

**Why this matters:** each of us gets an individual mark from the viva, based on the features we implemented and the features we reviewed. If you can't explain your own code, you can get a NIL mark. So everyone builds their own features, reviews someone else's, and has to explain both out loud on Mon 11 Jan. Nobody else can do that part for you.

## The dates

| Date | What is due |
|---|---|
| **Wed 9 Dec (tonight)** | Repo cloned, project imported into Eclipse, `*` commands tried, your free days for 10 to 19 Dec posted in the group chat |
| **Thu 10 Dec** | First small pull requests merged: Patron core (Haarisah), Loan class (Ayaan), Book status and details (Husray) |
| **Sun 13 Dec** | 40% band complete (4.1 to 4.8) |
| **Tue 15 Dec** | 50% band complete (5.1 to 5.3) |
| **Wed 16 Dec** | 60% band complete (6.1 to 6.5) |
| **Fri 18 Dec** | 70% band complete (7.1 to 7.5) |
| **Sat 19 Dec** | 80% band complete (8.1 to 8.4), full test run, code freeze, checklist filled in |
| **Sun 3 Jan and Thu 7 Jan** | Mock vivas (suggested, on Teams) |
| **Mon 11 Jan 2027, 12:15** | Viva, all three of us together |

## Terms used in this file

| Term | Plain English |
|---|---|
| Band | A mark range in the checklist (40%, 50%, 60%, 70%, 80%) and the features it needs |
| Feature | One numbered row in the checklist, e.g. 4.5 Borrow |
| Branch | Your own copy of the code for one feature, e.g. `haarisah-4.1-add-patron` |
| Pull request (PR) | Asking for your branch to be merged into `main`. Your reviewer approves it there. |
| Command | A class in `commands/` that performs one user action through `execute()`. Both the typed commands and the GUI use them. |
| `LibraryException` | The error type we throw for anything the user gets wrong, e.g. an unknown ID |
| Javadoc | The `/** ... */` comments above a method that describe it, its parameters, its return value and its errors |
| Soft delete | Marking a book or patron as deleted with a true/false flag, instead of removing it from the file |
| Mouse-only | The 80% GUI screens must work with clicks only: dropdowns and buttons, no typing |

## Before every coding session

- [ ] `git checkout main` then `git pull`
- [ ] Create or update your feature branch, and merge `main` into it
- [ ] Read the feature's row in plan section 3 and its tests in plan section 8
- [ ] Before committing: `git restore InteractiveLibrarySystem_dist/resources/data`

---

## Ayaan

**Features:** 4.4, 4.5, 4.8, 5.3, 6.4, 7.3, 7.4, 8.2. **Reviews:** Husray's work. **Also:** owns the repo and merges every approved pull request.

- [ ] **Wed 9 Dec:** repo set up, skeleton committed, package renamed to `sundaniel05`, Haarisah and Husray invited, `main` protected
- [ ] **Thu 10 Dec:** `Loan` class (constructor, getters, setters) merged as a small first pull request, so 4.2 and 4.6 aren't blocked
- [ ] **Fri 11 Dec:** 4.5 Borrow (`Patron.borrowBook`, `BorrowBook`, the `borrow` branch in `CommandParser`)
- [ ] **Fri 11 Dec:** 4.4 List patrons (`ListPatrons`, the `listpatrons` branch)
- [ ] **Fri 11 Dec:** review Husray's 4.2
- [ ] **Sat 12 to Sun 13 Dec:** 4.8 Save and load (`PatronDataManager`, `LoanDataManager`, uncomment the two lines in `LibraryData`). Check that the original 3-field `patrons.txt` still loads.
- [ ] **Sat 12 Dec:** review Husray's 4.7
- [ ] **Mon 14 to Tue 15 Dec:** 5.3 Unit tests (`BookTest`, `PatronTest` with JUnit 5; see plan section 8). Never touch the real data files.
- [ ] **Mon 14 Dec:** review Husray's 5.1
- [ ] **Tue 15 Dec:** review Husray's 6.1
- [ ] **Wed 16 Dec:** 6.4 Add patron form (`AddPatronWindow`, `memAdd`), using the `AddPatron` command
- [ ] **Wed 16 Dec:** 7.3 Borrow limit (limit field and getter in `Library`, checked in `BorrowBook`)
- [ ] **Wed 16 Dec:** review Husray's 6.5. Check the rollback with a read-only `loans.txt`, from both the CLI and the GUI.
- [ ] **Thu 17 Dec:** review Husray's 7.1
- [ ] **Fri 18 Dec:** 7.4 GUI delete (`booksDel`, `memDel`), using the `DeleteBook` and `DeletePatron` commands
- [ ] **Fri 18 Dec:** review Husray's 8.3
- [ ] **Sat 19 Dec:** 8.2 Issue GUI, mouse-only (`IssueBookWindow`, `booksIssue`)
- [ ] **Sat 19 Dec:** review Husray's 8.4, final merge, full test run on `main`
- [ ] **Be ready to answer:**
  - "Why does `Loan` hold references to `Book` and `Patron` and not just their IDs?"
  - "Why are loans loaded after books and patrons?"
  - "Where is the borrow limit, and why doesn't it stop existing loans loading from the file?"

## Haarisah

**Features:** 4.1, 4.3, 4.6, 5.2, 6.2, 6.3, 7.2, 7.5, 8.1. **Reviews:** Ayaan's work.

- [ ] **Thu 10 Dec:** Patron core merged as a small first pull request: constructor, getters, setters, `getBooks()` returning an unmodifiable list, and `Library.addPatron`, `getPatronByID`, `getPatrons`. **Everyone is waiting on this, so it comes first.**
- [ ] **Thu 10 Dec:** finish 4.1 Add patron (`AddPatron.execute`, the `addpatron` branch in `CommandParser`)
- [ ] **Fri 11 Dec:** 4.3 Show patron (`Patron.getDetailsLong`, `ShowPatron`, the `showpatron` branch)
- [ ] **Fri 11 Dec:** review Ayaan's 4.4 and 4.5
- [ ] **Sat 12 Dec:** 4.6 Return (`Patron.returnBook`, `ReturnBook`, including the "days overdue" message)
- [ ] **Sun 13 Dec:** review Ayaan's 4.8
- [ ] **Mon 14 Dec:** 5.2 Email (new `Patron` constructor alongside the old one, `AddPatron`, `PatronDataManager`)
- [ ] **Tue 15 Dec:** 6.2 Patrons view (`memView`, new `displayPatrons()` with the loan count)
- [ ] **Tue 15 Dec:** review Ayaan's 5.3
- [ ] **Wed 16 Dec:** 6.3 Patron click shows their books (listener on the patrons table)
- [ ] **Wed 16 Dec:** review Ayaan's 6.4 and 7.3
- [ ] **Thu 17 Dec:** 7.2 Soft delete patrons (`deleted` flag, `DeletePatron`, `deletepatron <id>`, hidden from `ListPatrons` and `displayPatrons()`)
- [ ] **Fri 18 Dec:** 7.5 Javadoc for the delete methods from 7.1 and 7.2. Check it with Project > Generate Javadoc.
- [ ] **Fri 18 Dec:** 8.1 Loan history (`returnDate` on `Loan`, history list on `Patron`, `ShowLoanHistory`, `loanhistory <id>`)
- [ ] **Fri 18 Dec:** review Ayaan's 7.4
- [ ] **Sat 19 Dec:** review Ayaan's 8.2, full test run on `main`
- [ ] **Be ready to answer:**
  - "Why does `getBooks()` return an unmodifiable list?"
  - "What has to change when a book is returned, and what goes wrong if only one side changes?"
  - "Why soft delete with a flag instead of removing the patron?"

## Husray (Hussain Mansour)

**Features:** 4.2, 4.7, 5.1, 6.1, 6.5, 7.1, 8.3, 8.4. **Reviews:** Haarisah's work.

- [ ] **Thu 10 Dec:** `Book.getStatus()`, `getDueDate()` and the book-only part of `getDetailsLong()` merged as a small first pull request
- [ ] **Fri 11 Dec:** finish 4.2 Show book (patron and due date when on loan, `ShowBook`, the `showbook` branch)
- [ ] **Fri 11 Dec:** review Haarisah's 4.1 and 4.3
- [ ] **Sat 12 Dec:** 4.7 Renew (`Patron.renewBook`, `Book.setDueDate`, `RenewBook`; new due date = old due date + loan period)
- [ ] **Sun 13 Dec:** review Haarisah's 4.6
- [ ] **Mon 14 Dec:** 5.1 Publisher (new `Book` and `AddBook` constructors alongside the old ones, `addbook` prompt, `AddBookWindow`, `BookDataManager`)
- [ ] **Mon 14 Dec:** review Haarisah's 5.2
- [ ] **Tue 15 Dec:** 6.1 Book click shows the patron (listener in `displayBooks()`)
- [ ] **Tue 15 to Wed 16 Dec:** 6.5 Auto-save and rollback (`changesState()` default method on `Command`, `CommandRunner`, used by `Main` and the GUI). Agree the design with Ayaan before coding.
- [ ] **Tue 15 to Wed 16 Dec:** review Haarisah's 6.2 and 6.3
- [ ] **Thu 17 Dec:** 7.1 Soft delete books (`deleted` flag, `DeleteBook`, `deletebook <id>`, hidden from `ListBooks` and `displayBooks()`, but still returned by `getBooks()`)
- [ ] **Thu 17 Dec:** review Haarisah's 7.2
- [ ] **Fri 18 Dec:** 8.3 Return GUI, mouse-only (`ReturnBookWindow`, `booksReturn`)
- [ ] **Fri 18 Dec:** review Haarisah's 7.5 and 8.1
- [ ] **Sat 19 Dec:** 8.4 Renew GUI, mouse-only (new `booksRenew` menu item, `RenewBookWindow`), full test run on `main`
- [ ] **Be ready to answer:**
  - "Why does `Book` work out its own status?"
  - "How does your rollback work, and how did you test it?"
  - "Why must `getBooks()` still return deleted books?"

---

## Everyone, by Sat 19 Dec

- [ ] Every one of your features passes its tests in plan section 8 and is merged
- [ ] Every pull request you reviewed has at least one specific comment from you
- [ ] Your rows in the checklist copy are filled in (plan section 10), with the Viva Comment column left empty
- [ ] You can explain each of your features in two minutes without notes
