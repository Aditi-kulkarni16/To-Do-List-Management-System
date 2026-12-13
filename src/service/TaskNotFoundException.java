package service;

// Custom exception created when a task ID does not exist.
public class TaskNotFoundException extends Exception {
    public TaskNotFoundException(String message) {
        super(message);
    }
}
