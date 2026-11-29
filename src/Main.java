import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final AssignmentManager manager =
            new AssignmentManager();

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("Welcome to AssignmentTracker!");

        while (running) {
            displayMenu();

            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addAssignment();
                    break;

                case 2:
                    manager.viewAssignments();
                    break;

                case 3:
                    editAssignment();
                    break;

                case 4:
                    deleteAssignment();
                    break;

                case 5:
                    completeAssignment();
                    break;

                case 6:
                    manager.sortByDueDate();
                    System.out.println("Sorted by due date.");
                    manager.viewAssignments();
                    break;

                case 7:
                    manager.sortByPriority();
                    System.out.println("Sorted by priority.");
                    manager.viewAssignments();
                    break;

                case 8:
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n===== AssignmentTracker =====");
        System.out.println("1. Add Assignment");
        System.out.println("2. View Assignments");
        System.out.println("3. Edit Assignment");
        System.out.println("4. Delete Assignment");
        System.out.println("5. Mark Assignment Complete");
        System.out.println("6. Sort by Due Date");
        System.out.println("7. Sort by Priority");
        System.out.println("8. Exit");
        System.out.println("=============================");
    }

    private static void addAssignment() {
        String name = readText("Assignment name: ");
        String course = readText("Course name: ");
        LocalDate dueDate = readDate();
        int priority = readPriority();

        Assignment assignment = new Assignment(
                name, course, dueDate, priority, false
        );

        manager.addAssignment(assignment);

        System.out.println("Assignment added successfully.");
    }

    private static void editAssignment() {
        int index = selectAssignment();

        if (index == -1) {
            return;
        }

        String name = readText("New assignment name: ");
        String course = readText("New course name: ");
        LocalDate dueDate = readDate();
        int priority = readPriority();

        manager.editAssignment(
                index, name, course, dueDate, priority
        );

        System.out.println("Assignment updated successfully.");
    }

    private static void deleteAssignment() {
        int index = selectAssignment();

        if (index == -1) {
            return;
        }

        manager.deleteAssignment(index);
        System.out.println("Assignment deleted successfully.");
    }

    private static void completeAssignment() {
        int index = selectAssignment();

        if (index == -1) {
            return;
        }

        manager.completeAssignment(index);
        System.out.println("Assignment marked as completed.");
    }

    private static int selectAssignment() {
        if (manager.isEmpty()) {
            System.out.println("No assignments available.");
            return -1;
        }

        manager.viewAssignments();

        int index = readInt("Enter assignment number: ") - 1;

        if (!manager.isValidIndex(index)) {
            System.out.println("Invalid assignment number.");
            return -1;
        }

        return index;
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String message) {
        while (true) {
            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
            } else if (input.contains(",")) {
                System.out.println("Please do not use commas.");
            } else {
                return input;
            }
        }
    }

    private static LocalDate readDate() {
        while (true) {
            System.out.print("Due date (YYYY-MM-DD): ");

            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date. Try again.");
            }
        }
    }

    private static int readPriority() {
        while (true) {
            System.out.println("1. High");
            System.out.println("2. Medium");
            System.out.println("3. Low");

            int priority = readInt("Select priority: ");

            if (priority >= 1 && priority <= 3) {
                return priority;
            }

            System.out.println("Invalid priority.");
        }
    }
}
