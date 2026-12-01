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
    // Important tasks come first, then the earliest due date.
    public List<Assignment> getSorted() {
        List<Assignment> copy = new ArrayList<>(assignments);
        copy.sort(Comparator.comparing(Assignment::isImportant).reversed()
                .thenComparing(Assignment::getDueDate));
        return copy;
    }
}