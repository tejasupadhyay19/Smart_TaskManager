package com.First;

public interface TaskOperations {
    void addTask(Task task);
    void viewTasks();
    void viewTasks(String categoryName);
    void updateTask(int id, String newTitle);
    void deleteTask(int id);
    void searchTask(int id);
    void markCompleted(int id);
}
