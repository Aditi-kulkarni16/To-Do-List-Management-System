TO-DO LIST MANAGEMENT SYSTEM - JAVA MINI PROJECT

TECHNOLOGIES
- Core Java
- JDBC
- MySQL

SETUP
1. Install and start MySQL.
2. Open MySQL Workbench or phpMyAdmin and run database.sql.
3. Open src/database/DBConnection.java.
4. Set USER and PASSWORD to match your local MySQL account.
5. Add MySQL Connector/J to the project's classpath.
6. Compile and run main.Main.

COMMAND LINE EXAMPLE (Windows; replace the JAR path with your downloaded connector JAR):
From the ToDoListManagement folder:

javac -cp ".;mysql-connector-j-26.10.0.jar" -d out src/database/DBConnection.java src/model/Task.java src/service/TaskOperations.java src/service/TaskNotFoundException.java src/service/TaskService.java src/main/ToDoList.java

java -cp "out;mysql-connector-j-26.10.0.jar" main.TodoList

On macOS/Linux, use : instead of ; in the classpath.

MENU
1 Add Task
2 View All Tasks
3 Search Task by ID
4 Update Task
5 Mark Task as Completed
6 Delete Task
7 Exit

NOTES
- Task IDs are generated automatically by MySQL.
- Dates must be entered in YYYY-MM-DD format.
- This is a console-based single-user mini project. It does not include login or notifications.
