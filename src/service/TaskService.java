package service;

import database.DBConnection;
import model.Task;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskService implements TaskOperations {

    // CREATE: Insert a new task.
    @Override
    public void addTask(Task task) throws SQLException {
        String sql = "INSERT INTO tasks (task_name, description, due_date, status) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, task.getTaskName());
            ps.setString(2, task.getDescription());
            ps.setDate(3, task.getDueDate());
            ps.setString(4, task.getStatus());
            ps.executeUpdate();
        }
    }

    // Method overloading: add a task using separate values.
    public void addTask(String name, String description, Date dueDate) throws SQLException {
        addTask(new Task(name, description, dueDate));
    }

    // READ: Display all tasks.
    @Override
    public List<Task> viewTasks() throws SQLException {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks ORDER BY task_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                tasks.add(mapTask(rs));
            }
        }
        return tasks;
    }

    // READ: Search by task ID.
    @Override
    public Task searchTask(int taskId) throws SQLException, TaskNotFoundException {
        String sql = "SELECT * FROM tasks WHERE task_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapTask(rs);
            }
        }
        throw new TaskNotFoundException("Task ID " + taskId + " was not found.");
    }

    // Method overloading: search by task name.
    public List<Task> searchTask(String taskName) throws SQLException {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks WHERE task_name LIKE ? ORDER BY task_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + taskName + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) tasks.add(mapTask(rs));
            }
        }
        return tasks;
    }

    // UPDATE: Change task details.
    @Override
    public boolean updateTask(int taskId, Task task) throws SQLException {
        String sql = "UPDATE tasks SET task_name=?, description=?, due_date=? WHERE task_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, task.getTaskName());
            ps.setString(2, task.getDescription());
            ps.setDate(3, task.getDueDate());
            ps.setInt(4, taskId);
            return ps.executeUpdate() > 0;
        }
    }

    // UPDATE: Mark a task as completed.
    @Override
    public boolean markCompleted(int taskId) throws SQLException {
        String sql = "UPDATE tasks SET status='Completed' WHERE task_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            return ps.executeUpdate() > 0;
        }
    }

    // DELETE: Remove a task.
    @Override
    public boolean deleteTask(int taskId) throws SQLException {
        String sql = "DELETE FROM tasks WHERE task_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            return ps.executeUpdate() > 0;
        }
    }

    private Task mapTask(ResultSet rs) throws SQLException {
        return new Task(rs.getInt("task_id"), rs.getString("task_name"),
                rs.getString("description"), rs.getDate("due_date"), rs.getString("status"));
    }
}
