import java.util.ArrayList;
import java.util.List;

public class Tracker {
    private final List<Assignment> assignments = new ArrayList<>();

    public void add(Assignment a) {
        assignments.add(a);
    }

    public List<Assignment> getAll() {
        return assignments;
    }
}