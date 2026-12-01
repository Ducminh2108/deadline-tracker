import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Path DATA_FILE = Path.of("assignments.csv");

    public static void main(String[] args) {
        Tracker tracker = new Tracker();
        try {
            tracker.load(DATA_FILE);
        } catch (IOException e) {
            System.out.println("Could not read " + DATA_FILE + ": " + e.getMessage());
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n1) Add assignment  2) View assignments  3) Mark complete  4) Quit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addAssignment(scanner, tracker);
                case "2" -> viewAssignments(tracker);
                case "3" -> markComplete(scanner, tracker);
                case "4" -> running = false;
                default -> System.out.println("Please enter 1, 2, 3, or 4.");
            }
        }

        try {
            tracker.save(DATA_FILE);
        } catch (IOException e) {
            System.out.println("Could not save: " + e.getMessage());
        }
        System.out.println("Goodbye.");
    }

    private static void addAssignment(Scanner scanner, Tracker tracker) {
        System.out.print("Name: ");
        // Commas are replaced because they would break the CSV format.
        String name = scanner.nextLine().trim().replace(",", " ");
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Due date (yyyy-MM-dd): ");
        LocalDate date;
        try {
            date = LocalDate.parse(scanner.nextLine().trim());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use the format 2026-12-05.");
            return;
        }

        System.out.print("Important? (y/n): ");
        boolean important = scanner.nextLine().trim().equalsIgnoreCase("y");

        tracker.add(new Assignment(name, date, important));
        System.out.println("Added.");
    }

    private static void viewAssignments(Tracker tracker) {
        List<Assignment> assignments = tracker.getSorted();
        if (assignments.isEmpty()) {
            System.out.println("No assignments yet.");
            return;
        }
        for (Assignment a : assignments) {
            System.out.println(a);
        }
    }

    private static void markComplete(Scanner scanner, Tracker tracker) {
        List<Assignment> sorted = tracker.getSorted();
        if (sorted.isEmpty()) {
            System.out.println("No assignments yet.");
            return;
        }
        for (int i = 0; i < sorted.size(); i++) {
            System.out.println((i + 1) + ") " + sorted.get(i));
        }

        System.out.print("Number to mark complete: ");
        int number;
        try {
            number = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a number.");
            return;
        }
        if (number < 1 || number > sorted.size()) {
            System.out.println("No assignment with that number.");
            return;
        }

        // The sorted list is a copy of the list, but it holds the same Assignment
        // objects, so marking one here also updates the one stored in the Tracker.
        sorted.get(number - 1).markCompleted();
        System.out.println("Marked complete.");
    }
}