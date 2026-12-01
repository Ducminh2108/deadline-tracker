import java.time.LocalDate;

public class Assignment {
    private final String name;
    private final LocalDate dueDate;
    private final boolean important;
    private boolean completed;

    public Assignment(String name, LocalDate dueDate, boolean important) {
        this(name, dueDate, important, false);
    }

    public Assignment(String name, LocalDate dueDate, boolean important, boolean completed) {
        this.name = name;
        this.dueDate = dueDate;
        this.important = important;
        this.completed = completed;
    }

    public String getName() { return name; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isImportant() { return important; }
    public boolean isCompleted() { return completed; }

    public void markCompleted() {
        completed = true;
    }

    @Override
    public String toString() {
        String marker = completed ? "[x] " : (important ? "[!] " : "[ ] ");
        return marker + name + " (due " + dueDate + ")";
    }
}