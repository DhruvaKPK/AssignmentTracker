import java.time.LocalDate;

public class Assignment {
    private String name;
    private String course;
    private LocalDate dueDate;
    private int priority;
    private boolean completed;

    public Assignment(String name, String course,
                      LocalDate dueDate, int priority,
                      boolean completed) {
        this.name = name;
        this.course = course;
        this.dueDate = dueDate;
        this.priority = priority;
        this.completed = completed;
    }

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

    public String getPriorityName() {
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

    public String toCSV() {
        return name + "," + course + "," + dueDate
                + "," + priority + "," + completed;
    }

    public static Assignment fromCSV(String line) {
        String[] data = line.split(",", -1);

        if (data.length != 5) {
            throw new IllegalArgumentException("Invalid assignment data.");
        }

        return new Assignment(
                data[0],
                data[1],
                LocalDate.parse(data[2]),
                Integer.parseInt(data[3]),
                Boolean.parseBoolean(data[4])
        );
    }

    @Override
    public String toString() {
        return name
                + " | Course: " + course
                + " | Due: " + dueDate
                + " | Priority: " + getPriorityName()
                + " | Status: "
                + (completed ? "Completed" : "Pending");
    }
}
