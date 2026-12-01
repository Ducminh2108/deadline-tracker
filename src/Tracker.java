import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Tracker {
    private final List<Assignment> assignments = new ArrayList<>();

    public void add(Assignment a) {
        assignments.add(a);
    }

    public List<Assignment> getAll() {
        return assignments;
    }

    // Sort a copy so the stored order stays untouched.
    // Finished tasks sink to the bottom, then important first, then earliest due date.
    public List<Assignment> getSorted() {
        List<Assignment> copy = new ArrayList<>(assignments);
        copy.sort(Comparator.comparing(Assignment::isCompleted)
                .thenComparing(Assignment::isImportant, Comparator.reverseOrder())
                .thenComparing(Assignment::getDueDate));
        return copy;
    }

    // CSV was chosen over JSON because the data is only 4 flat fields.
    public void save(Path file) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Assignment a : assignments) {
            lines.add(a.getName() + "," + a.getDueDate() + "," + a.isImportant()
                    + "," + a.isCompleted());
        }
        Files.write(file, lines);
    }

    // A missing file just means first run, so it is not treated as an error.
    public void load(Path file) throws IOException {
        if (!Files.exists(file)) {
            return;
        }
        for (String line : Files.readAllLines(file)) {
            String[] parts = line.split(",");
            // Files saved before the "completed" feature have only 3 fields,
            // so both 3 and 4 are accepted and completed defaults to false.
            if (parts.length != 3 && parts.length != 4) {
                System.out.println("Skipping bad line: " + line);
                continue;
            }
            try {
                boolean completed = parts.length == 4 && Boolean.parseBoolean(parts[3]);
                assignments.add(new Assignment(
                        parts[0], LocalDate.parse(parts[1]),
                        Boolean.parseBoolean(parts[2]), completed));
            } catch (DateTimeParseException e) {
                System.out.println("Skipping line with bad date: " + line);
            }
        }
    }
}