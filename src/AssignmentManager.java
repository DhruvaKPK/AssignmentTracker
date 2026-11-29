import java.util.ArrayList;
import java.util.Comparator;
import java.time.LocalDate;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class AssignmentManager {
    private final ArrayList<Assignment> assignments;
    private final String fileName = "assignments.csv";

    public AssignmentManager() {
        assignments = new ArrayList<>();
        loadAssignments();
    }

    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
        saveAssignments();
    }

    public void viewAssignments() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments found.");
            return;
        }

        System.out.println("\n--- Assignments ---");

        for (int i = 0; i < assignments.size(); i++) {
            System.out.println(
                    (i + 1) + ". " + assignments.get(i)
            );
        }
    }

    public boolean editAssignment(int index, String name,
                                  String course, LocalDate dueDate,
                                  int priority) {
        if (!isValidIndex(index)) {
            return false;
        }

        Assignment assignment = assignments.get(index);

        assignment.setName(name);
        assignment.setCourse(course);
        assignment.setDueDate(dueDate);
        assignment.setPriority(priority);

        saveAssignments();
        return true;
    }

    public boolean deleteAssignment(int index) {
        if (!isValidIndex(index)) {
            return false;
        }

        assignments.remove(index);
        saveAssignments();
        return true;
    }

    public boolean completeAssignment(int index) {
        if (!isValidIndex(index)) {
            return false;
        }

        assignments.get(index).setCompleted(true);
        saveAssignments();
        return true;
    }

    public void sortByDueDate() {
        assignments.sort(
                Comparator.comparing(Assignment::getDueDate)
        );

        saveAssignments();
    }

    public void sortByPriority() {
        assignments.sort(
                Comparator.comparingInt(Assignment::getPriority)
                        .thenComparing(Assignment::getDueDate)
        );

        saveAssignments();
    }

    public boolean isValidIndex(int index) {
        return index >= 0 && index < assignments.size();
    }

    public boolean isEmpty() {
        return assignments.isEmpty();
    }

    public int getAssignmentCount() {
        return assignments.size();
    }

    public void saveAssignments() {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(fileName))) {

            for (Assignment assignment : assignments) {
                writer.write(assignment.toCSV());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println(
                    "Error saving assignments: " + e.getMessage()
            );
        }
    }

    public void loadAssignments() {
        File file = new File(fileName);

        if (!file.exists()) {
            return;
        }

        assignments.clear();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    try {
                        assignments.add(Assignment.fromCSV(line));
                    } catch (RuntimeException e) {
                        System.out.println(
                                "Skipped invalid assignment data."
                        );
                    }
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Error loading assignments: " + e.getMessage()
            );
        }
    }
}
