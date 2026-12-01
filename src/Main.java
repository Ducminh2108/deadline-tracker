import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n1) Add assignment  2) View assignments  3) Quit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> System.out.println("Add is not built yet.");
                case "2" -> System.out.println("View is not built yet.");
                case "3" -> running = false;
                default -> System.out.println("Please enter 1, 2, or 3.");
            }
        }

        System.out.println("Goodbye.");
    }
}