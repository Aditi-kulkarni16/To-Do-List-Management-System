package model;

import java.sql.Date;

public class Task {
    private int taskId;
    private String taskName;
    private String description;
    private Date dueDate;
    private String status;

    // Constructor used when adding a new task.
    public Task(String taskName, String description, Date dueDate) {
        this.taskName = taskName;
        this.description = description;
        this.dueDate = dueDate;
        this.status = "Pending";
    }

    // Constructor used when reading a task from the database.
    public Task(int taskId, String taskName, String description, Date dueDate, String status) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.description = description;
        this.dueDate = dueDate;
        this.status = status;
    }

    public int getTaskId() { return taskId; }
    public String getTaskName() { return taskName; }
    public String getDescription() { return description; }
    public Date getDueDate() { return dueDate; }
    public String getStatus() { return status; }

    public void setTaskName(String taskName) { this.taskName = taskName; }
    public void setDescription(String description) { this.description = description; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }
    public void setStatus(String status) { this.status = status; }
}
