import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Main class for the AssignmentTracker application.
 * Handles user input and the command-line interface.
 */
public class Main {

    public static void main(String[] args) {

        // Creates the scanner and assignment manager.
        Scanner scanner = new Scanner(System.in);
        AssignmentManager manager = new AssignmentManager();

        boolean running = true;

        System.out.println("Welcome to AssignmentTracker!");

        // Keeps displaying the menu until the user chooses to exit.
        while (running) {

            displayMenu();

            int choice = readInt(scanner, "Enter your choice: ");

            // Calls the appropriate method based on the user's choice.
            switch (choice) {

                case 1:
                    addAssignment(scanner, manager);
                    break;

                case 2:
                    manager.viewAssignments();
                    break;

                case 3:
                    editAssignment(scanner, manager);
                    break;

                case 4:
                    deleteAssignment(scanner, manager);
                    break;

                case 5:
                    completeAssignment(scanner, manager);
                    break;

                case 6:
                    manager.sortByDueDate();
                    break;

                case 7:
                    manager.sortByPriority();
                    break;

                case 8:
                    manager.saveToFile();
                    running = false;
                    System.out.println("Thank you for using AssignmentTracker!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        // Closes the scanner after the program finishes.
        scanner.close();
    }

    // Displays all available features in the application.
    private static void displayMenu() {
        System.out.println("\n==============================");
        System.out.println("      ASSIGNMENT TRACKER");
        System.out.println("==============================");
        System.out.println("1. Add Assignment");
        System.out.println("2. View Assignments");
        System.out.println("3. Edit Assignment");
        System.out.println("4. Delete Assignment");
        System.out.println("5. Mark Assignment as Completed");
        System.out.println("6. Sort by Due Date");
        System.out.println("7. Sort by Priority");
        System.out.println("8. Exit");
        System.out.println("==============================");
    }

    // Collects information and creates a new assignment object.
    private static void addAssignment(Scanner scanner,
                                      AssignmentManager manager) {

        System.out.println("\n--- Add Assignment ---");

        String name = readText(scanner, "Assignment name: ");
        String course = readText(scanner, "Course: ");
        LocalDate dueDate = readDate(scanner);
        int priority = readPriority(scanner);

        Assignment assignment = new Assignment(
                name, course, dueDate, priority
        );

        manager.addAssignment(assignment);
    }

    // Allows the user to update an existing assignment.
    private static void editAssignment(Scanner scanner,
                                       AssignmentManager manager) {

        if (manager.isEmpty()) {
            System.out.println("No assignments to edit.");
            return;
        }

        manager.viewAssignments();

        // Subtracts one because ArrayList indexes start at zero.
        int index = readInt(
                scanner, "Enter assignment number to edit: "
        ) - 1;

        if (!manager.isValidIndex(index)) {
            System.out.println("Invalid assignment number.");
            return;
        }

        String name = readText(scanner, "New assignment name: ");
        String course = readText(scanner, "New course: ");
        LocalDate dueDate = readDate(scanner);
        int priority = readPriority(scanner);

        manager.editAssignment(index, name, course, dueDate, priority);
    }

    // Allows the user to remove an assignment.
    private static void deleteAssignment(Scanner scanner,
                                         AssignmentManager manager) {

        if (manager.isEmpty()) {
            System.out.println("No assignments to delete.");
            return;
        }

        manager.viewAssignments();

        int index = readInt(
                scanner, "Enter assignment number to delete: "
        ) - 1;

        manager.deleteAssignment(index);
    }

    // Allows the user to mark an assignment as completed.
    private static void completeAssignment(Scanner scanner,
                                           AssignmentManager manager) {

        if (manager.isEmpty()) {
            System.out.println("No assignments to complete.");
            return;
        }

        manager.viewAssignments();

        int index = readInt(
                scanner, "Enter assignment number to complete: "
        ) - 1;

        manager.completeAssignment(index);
    }

    // Validates numerical input to prevent the program from crashing
    // when the user enters letters instead of numbers.
    private static int readInt(Scanner scanner, String prompt) {

        while (true) {
            System.out.print(prompt);

            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Prevents empty names and courses.
    // Commas are not allowed because they separate fields in the CSV file.
    private static String readText(Scanner scanner, String prompt) {

        while (true) {
            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Input cannot be empty.");
            } else if (input.contains(",")) {
                System.out.println("Please do not include commas.");
            } else {
                return input;
            }
        }
    }

    // Ensures the user enters a valid date in YYYY-MM-DD format.
    private static LocalDate readDate(Scanner scanner) {

        while (true) {
            System.out.print("Due date (YYYY-MM-DD): ");

            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println(
                        "Invalid date. Please use YYYY-MM-DD."
                );
            }
        }
    }

    // Ensures priority is within the supported range of 1 to 3.
    private static int readPriority(Scanner scanner) {

        while (true) {
            System.out.println("Priority levels:");
            System.out.println("1. High");
            System.out.println("2. Medium");
            System.out.println("3. Low");

            int priority = readInt(scanner, "Enter priority: ");

            if (priority >= 1 && priority <= 3) {
                return priority;
            }

            System.out.println("Please enter a priority from 1 to 3.");
        }
    }
}
