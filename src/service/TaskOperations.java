package service;

import model.Task;
import java.sql.SQLException;
import java.util.List;

public interface TaskOperations {
    void addTask(Task task) throws SQLException;
    List<Task> viewTasks() throws SQLException;
    Task searchTask(int taskId) throws SQLException, TaskNotFoundException;
    boolean updateTask(int taskId, Task task) throws SQLException;
    boolean markCompleted(int taskId) throws SQLException;
    boolean deleteTask(int taskId) throws SQLException;
}
