import java.time.LocalDate;

/**
 * Represents an assignment with a name, course, deadline,
 * priority, and completion status.
 */
public class Assignment {

    private String name;
    private String course;
    private LocalDate dueDate;
    private int priority;
    private boolean completed;

    // Creates a new assignment that is incomplete by default.
    public Assignment(String name, String course,
                      LocalDate dueDate, int priority) {
        this.name = name;
        this.course = course;
        this.dueDate = dueDate;
        this.priority = priority;
        this.completed = false;
    }

    // Getter methods provide access to assignment information.
    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }

    // Setter methods allow existing assignments to be edited.
    public void setName(String name) {
        this.name = name;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    // Converts the numerical priority into readable text.
    public String getPriorityText() {
        switch (priority) {
            case 1:
                return "High";
            case 2:
                return "Medium";
            case 3:
                return "Low";
            default:
                return "Unknown";
        }
    }

    // Converts the assignment into a CSV row for file storage.
    public String toCSV() {
        return name + "," + course + "," + dueDate + ","
                + priority + "," + completed;
    }

    // Reconstructs an assignment from a saved CSV row.
    public static Assignment fromCSV(String line) {
        String[] parts = line.split(",", -1);

        if (parts.length != 5) {
            throw new IllegalArgumentException("Invalid CSV row");
        }

        Assignment assignment = new Assignment(
                parts[0],
                parts[1],
                LocalDate.parse(parts[2]),
                Integer.parseInt(parts[3])
        );

        assignment.setCompleted(Boolean.parseBoolean(parts[4]));

        return assignment;
    }

    // Formats assignment information for display in the terminal.
    @Override
    public String toString() {
        return "Name: " + name
                + " | Course: " + course
                + " | Due: " + dueDate
                + " | Priority: " + getPriorityText()
                + " | Status: "
                + (completed ? "Completed" : "Incomplete");
    }
}
