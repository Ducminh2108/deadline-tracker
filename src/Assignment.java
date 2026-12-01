import java.time.LocalDate;

public class Assignment {
    private final String name;
    private final LocalDate dueDate;
    private final boolean important;

    public Assignment(String name, LocalDate dueDate, boolean important) {
        this.name = name;
        this.dueDate = dueDate;
        this.important = important;
    }

    public String getName() { return name; }
    public LocalDate getDueDate() { return dueDate; }
    public boolean isImportant() { return important; }

    @Override
    public String toString() {
        return (important ? "[!] " : "[ ] ") + name + " (due " + dueDate + ")";
    }
}