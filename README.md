# Deadline Tracker

A Java command-line tool that shows which assignments to work on first.

## The Problem
I'm building a command-line deadline tracker because keeping up with assignments across multiple classes is harder than it should be. Due dates end up scattered between Ed, course sites, and my own notes, and it's easy to miss something or spend time on a less urgent task while a bigger deadline sneaks up. My tool will let me add assignments with a due date and importance level, then show me what to tackle first. I care about this because staying on top of my coursework matters to me, and I'd actually use a simple tool like this every week.

## How It Works
The program shows a menu in the terminal. You add assignments (name, due date, important or not), and it keeps them in a list. When you view the list, it sorts the assignments so important ones come first, and within each group the earliest due date comes first. On quit, the list is saved to a CSV file, and it is loaded again on the next start.

Main.java handles the menu and user input, Tracker.java manages the list, sorting, and file saving, and Assignment.java represents one assignment.

![System diagram](docs/system-diagram.jpg)

## Tech Stack
- Java 17 or newer (standard library only)
- Plain CSV file for data storage
- Git and GitHub

## Setup
You need the Java JDK (17 or newer) and Git installed.

```
git clone https://github.com/Ducminh2108/deadline-tracker.git
cd deadline-tracker/src
javac *.java
java Main
```

Example run:

```
1) Add assignment  2) View assignments  3) Mark complete  4) Quit
Choose: 1
Name: Homework 1
Due date (yyyy-MM-dd): 2026-12-05
Important? (y/n): y
Added.

1) Add assignment  2) View assignments  3) Mark complete  4) Quit
Choose: 2
[!] Homework 1 (due 2026-12-05)
```

Assignments are saved to `assignments.csv` in the folder you run the program from.

## Roadmap
- [x] Add an assignment (name, due date, importance)
- [x] View assignments sorted by what to do first
- [x] Save and load the list from a local file
- [x] Input validation (empty name, bad dates, commas in names)
- [x] Mark assignments as complete
- [ ] Edit or delete an assignment
- [ ] Filter by class or show only what is due this week

## Demo
[Watch the video here](https://drive.google.com/drive/folders/1AjlyFICvr97DK7_PqwvLfke-WJL9cuX0?usp=sharing)