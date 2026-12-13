package main;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import model.Task;
import service.TaskNotFoundException;
import service.TaskService;

public class TodoList {
    private static final Scanner sc = new Scanner(System.in);
    private static final TaskService service = new TaskService();

    public static void main(String[] args) {
        try {
            // Check database connection before showing the menu.
            try (java.sql.Connection con = database.DBConnection.getConnection()) {
                System.out.println("Database connected successfully!");
            }

            int choice;
            do {
                showMenu();
                choice = readInt("Enter your choice: ");
                try {
                    switch (choice) {
                        case 1: addTask(); break;
                        case 2: displayTasks(service.viewTasks()); break;
                        case 3: searchTask(); break;
                        case 4: updateTask(); break;
                        case 5: markCompleted(); break;
                        case 6: deleteTask(); break;
                        case 7: System.out.println("Thank you for using To-Do List!"); break;
                        default: System.out.println("Invalid choice. Please try again.");
                    }
                } catch (SQLException e) {
                    System.out.println("Database error: " + e.getMessage());
                }
            } while (choice != 7);
        } catch (SQLException e) {
            System.out.println("Could not connect to database. Check MySQL and DBConnection settings.");
            System.out.println("Details: " + e.getMessage());
        }
    }

    private static void showMenu() {
        System.out.println("\n===== TO-DO LIST MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Task");
        System.out.println("2. View All Tasks");
        System.out.println("3. Search Task by ID");
        System.out.println("4. Update Task");
        System.out.println("5. Mark Task as Completed");
        System.out.println("6. Delete Task");
        System.out.println("7. Exit");
    }

    private static void addTask() throws SQLException {
        System.out.println("\n--- Add Task ---");
        String name = readText("Task name: ");
        String description = readText("Description: ");
        Date dueDate = readDate("Due date (YYYY-MM-DD): ");
        service.addTask(name, description, dueDate); // Calls overloaded method.
        System.out.println("Task added successfully!");
    }

    private static void searchTask() throws SQLException {
        int id = readInt("Enter task ID: ");
        try {
            displayTask(service.searchTask(id));
        } catch (TaskNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateTask() throws SQLException {
        int id = readInt("Enter task ID to update: ");
        String name = readText("New task name: ");
        String description = readText("New description: ");
        Date dueDate = readDate("New due date (YYYY-MM-DD): ");
        boolean updated = service.updateTask(id, new Task(name, description, dueDate));
        System.out.println(updated ? "Task updated successfully!" : "Task ID not found.");
    }

    private static void markCompleted() throws SQLException {
        int id = readInt("Enter task ID: ");
        boolean updated = service.markCompleted(id);
        System.out.println(updated ? "Task marked as completed!" : "Task ID not found.");
    }

    private static void deleteTask() throws SQLException {
        int id = readInt("Enter task ID to delete: ");
        boolean deleted = service.deleteTask(id);
        System.out.println(deleted ? "Task deleted successfully!" : "Task ID not found.");
    }

    private static void displayTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        for (Task task : tasks) displayTask(task);
    }

    private static void displayTask(Task task) {
        System.out.println("\nTask ID: " + task.getTaskId());
        System.out.println("Name: " + task.getTaskName());
        System.out.println("Description: " + task.getDescription());
        System.out.println("Due Date: " + task.getDueDate());
        System.out.println("Status: " + task.getStatus());
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static Date readDate(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Date.valueOf(sc.nextLine().trim());
            } catch (IllegalArgumentException e) {
                System.out.println("Enter date in YYYY-MM-DD format, for example 2026-12-31.");
            }
        }
    }
}
