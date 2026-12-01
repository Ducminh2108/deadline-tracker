import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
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
            System.out.println("\n1) Add assignment  2) View assignments  3) Quit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addAssignment(scanner, tracker);
                case "2" -> viewAssignments(tracker);
                case "3" -> running = false;
                default -> System.out.println("Please enter 1, 2, or 3.");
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
        String name = scanner.nextLine().trim();

        System.out.print("Due date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine().trim());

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
}