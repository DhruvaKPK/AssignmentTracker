import java.util.ArrayList;
import java.util.Comparator;
import java.time.LocalDate;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Manages assignment operations, sorting, and file storage.
 */
public class AssignmentManager {

    // An ArrayList allows the number of assignments to change dynamically.
    private final ArrayList<Assignment> assignments;

    // Stores assignment data between program sessions.
    private static final String FILE_NAME = "assignments.csv";

    // Initializes the list and loads previously saved assignments.
    public AssignmentManager() {
        assignments = new ArrayList<>();
        loadFromFile();
    }

    // Adds a new assignment and saves the updated list.
    public void addAssignment(Assignment assignment) {
        assignments.add(assignment);
        saveToFile();
        System.out.println("Assignment added successfully!");
    }

    // Displays every assignment with a number for easy selection.
    public void viewAssignments() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments found.");
            return;
        }

        System.out.println("\n--- Your Assignments ---");

        for (int i = 0; i < assignments.size(); i++) {
            System.out.println((i + 1) + ". " + assignments.get(i));
        }
    }

    // Checks whether the selected assignment number exists.
    public boolean isValidIndex(int index) {
        return index >= 0 && index < assignments.size();
    }

    // Returns whether the assignment list is empty.
    public boolean isEmpty() {
        return assignments.isEmpty();
    }

    // Updates the information of an existing assignment.
    public void editAssignment(int index, String name,
                               String course, LocalDate dueDate,
                               int priority) {

        if (!isValidIndex(index)) {
            System.out.println("Invalid assignment number.");
            return;
        }

        Assignment assignment = assignments.get(index);

        assignment.setName(name);
        assignment.setCourse(course);
        assignment.setDueDate(dueDate);
        assignment.setPriority(priority);

        saveToFile();
        System.out.println("Assignment updated successfully!");
    }

    // Removes the selected assignment from the list.
    public void deleteAssignment(int index) {
        if (!isValidIndex(index)) {
            System.out.println("Invalid assignment number.");
            return;
        }

        assignments.remove(index);

        saveToFile();
        System.out.println("Assignment deleted successfully!");
    }

    // Changes an assignment's completion status to completed.
    public void completeAssignment(int index) {
        if (!isValidIndex(index)) {
            System.out.println("Invalid assignment number.");
            return;
        }

        assignments.get(index).setCompleted(true);

        saveToFile();
        System.out.println("Assignment marked as completed!");
    }

    // Sorts assignments from the earliest to the latest deadline.
    public void sortByDueDate() {
        assignments.sort(
                Comparator.comparing(Assignment::getDueDate)
        );

        saveToFile();

        System.out.println("Assignments sorted by due date.");
        viewAssignments();
    }

    // Sorts assignments by priority, with high priority appearing first.
    // Priority 1 is high, 2 is medium, and 3 is low.
    public void sortByPriority() {
        assignments.sort(
                Comparator.comparingInt(Assignment::getPriority)
        );

        saveToFile();

        System.out.println("Assignments sorted by priority.");
        viewAssignments();
    }

    // Saves all assignments to a CSV file.
    // The file is overwritten so edits and deletions are also saved.
    public void saveToFile() {

        // Try-with-resources automatically closes the writer.
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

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

    // Loads previously saved assignments when the program starts.
    public void loadFromFile() {

        // Try-with-resources automatically closes the reader.
        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            // Reads each CSV row and converts it into an assignment.
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    try {
                        assignments.add(Assignment.fromCSV(line));
                    } catch (RuntimeException e) {
                        System.out.println(
                                "Skipped an invalid assignment."
                        );
                    }
                }
            }

        } catch (FileNotFoundException e) {

            // A missing file is normal when running the program
            // for the first time.

        } catch (IOException e) {
            System.out.println(
                    "Error loading assignments: " + e.getMessage()
            );
        }
    }
}
