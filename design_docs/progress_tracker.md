# CMP5332 Progress Tracker

Tracks each feature against the assessment checklist. The design and the rules live in `CMP5332_Group_Plan.md`; this file only tracks what is done and what is left. Tick a box only once the step is actually finished: the pull request is merged and the feature passes its tests in plan section 8.

**Last updated:** Wed 16 Dec 2026

**Key dates**
- **Sun 13 Dec:** 40% band complete
- **Sat 19 Dec:** 80% band complete, code freeze
- **Mon 11 Jan 2027, 12:15:** viva

An 80% feature isn't marked unless every feature below it is complete, so a late 4.x to 7.x feature takes priority over any 8.x work.

---

## 1. Blockers (everything else waits on these)

- [x] Repo created, skeleton committed, package renamed, both collaborators added (Ayaan)
- [ ] Everyone has imported the project into Eclipse and run the `*` commands
- [ ] Everyone has posted their free days for 10 to 19 Dec
- [x] Patron core merged (Haarisah, Thu 10 Dec)
- [x] `Loan` class merged (Ayaan, Thu 10 Dec)
- [ ] Official submission deadline and method found on Moodle (plan Open question 1)

---

## 2. Features

Status: `todo`, `in progress`, `in review`, `merged`. "PR" is the pull request number.

### 40% band (due Sun 13 Dec)

| Feature | Implemented by | Reviewed by | Status | PR |
|---|---|---|---|---|
| 4.1 Add patron | Haarisah | Husray | in progress | #6 (Patron core) |
| 4.2 Show book | Husray | Ayaan | todo | |
| 4.3 Show patron | Haarisah | Husray | todo | |
| 4.4 List patrons | Ayaan | Haarisah | merged | #7 |
| 4.5 Borrow | Ayaan | Haarisah | merged | #1 (Loan), #5 |
| 4.6 Return | Haarisah | Husray | todo | |
| 4.7 Renew | Husray | Ayaan | todo | |
| 4.8 Save and load | Ayaan | Haarisah | merged | #8 |

### 50% band (due Tue 15 Dec)

| Feature | Implemented by | Reviewed by | Status | PR |
|---|---|---|---|---|
| 5.1 Publisher | Husray | Ayaan | todo | |
| 5.2 Email | Haarisah | Husray | todo | |
| 5.3 Unit tests | Ayaan | Haarisah | todo | |

### 60% band (due Wed 16 Dec)

| Feature | Implemented by | Reviewed by | Status | PR |
|---|---|---|---|---|
| 6.1 GUI: book click shows patron | Husray | Ayaan | todo | |
| 6.2 GUI: Patrons > View | Haarisah | Husray | todo | |
| 6.3 GUI: patron click shows books | Haarisah | Husray | todo | |
| 6.4 GUI: Patrons > Add form | Ayaan | Haarisah | todo | |
| 6.5 Auto-save with rollback | Husray | Ayaan | todo | |

### 70% band (due Fri 18 Dec)

| Feature | Implemented by | Reviewed by | Status | PR |
|---|---|---|---|---|
| 7.1 Soft delete books | Husray | Ayaan | todo | |
| 7.2 Soft delete patrons | Haarisah | Husray | todo | |
| 7.3 Borrow limit | Ayaan | Haarisah | in progress | |
| 7.4 GUI: delete books and patrons | Ayaan | Haarisah | todo | |
| 7.5 Javadoc for the delete methods | Haarisah | Husray | todo | |

### 80% band (due Sat 19 Dec)

| Feature | Implemented by | Reviewed by | Status | PR |
|---|---|---|---|---|
| 8.1 Loan history | Haarisah | Husray | todo | |
| 8.2 GUI: Books > Issue | Ayaan | Haarisah | todo | |
| 8.3 GUI: Books > Return | Husray | Ayaan | todo | |
| 8.4 GUI: Books > Renew | Husray | Ayaan | todo | |

---

## 3. Final checks (Sat 19 Dec)

- [ ] Full manual test run (plan section 8) on `main`, starting from the original data files
- [ ] All unit tests pass in Eclipse
- [ ] No existing method removed, and the project structure is unchanged (compare against `provided/`)
- [ ] Every GUI action goes through a Command, and every 8.x screen is mouse-only
- [ ] Each person's checklist copy filled in, with the Viva Comment column left empty
- [ ] Submission method confirmed and submission prepared

---

## 4. Open questions for Dr Sun

Copied from the end of the plan. Tick each one when it's answered, and write the answer next to it.

- [ ] Official submission deadline and method
- [ ] Package name: does `sundaniel05` work, given hyphens aren't allowed in Java package names?
- [ ] Does the mouse-only rule apply only to 8.1 to 8.4, or also to the 6.4 form?
- [ ] Do read-only GUI popups also have to go through Commands?
- [ ] Is our `loans.txt` format acceptable?
- [ ] Can tests go in a new package inside `src`? Is JUnit 5 acceptable?
- [ ] Does each person's checklist copy show the whole group's table?
- [ ] Is the viva online or on campus?
- [ ] Is an approved GitHub pull request acceptable evidence for "Reviewed by"?
