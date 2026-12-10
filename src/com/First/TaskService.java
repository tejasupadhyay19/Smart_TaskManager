package com.First;

import java.util.HashMap;
import java.util.Map;

public class TaskService implements TaskOperations {
    private Map<Integer, Task> tasks = new HashMap<>();

    @Override
    public void addTask(Task task) {
        tasks.put(task.getId(), task);
        System.out.println("Task added.");
    }

    @Override
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        for (Task task : tasks.values()) {
            task.displayTask();
        }
    }
    
    @Override
    public void viewTasks(String categoryName) {
        boolean found = false;
        for (Task task : tasks.values()) {
            if (task.getCategory() != null
                    && task.getCategory().getName().equalsIgnoreCase(categoryName)) {
                task.displayTask();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No " + categoryName + " tasks found.");
        }
    }

    
    @Override
    public void updateTask(int id, String newTitle) {
        Task task = tasks.get(id);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }
        task.setTitle(newTitle);
        System.out.println("Task updated.");
    }

    @Override
    public void deleteTask(int id) {
        if (tasks.remove(id) == null) {
            System.out.println("Task not found.");
            return;
        }
        System.out.println("Task deleted.");
    }

    @Override
    public void searchTask(int id) {
        Task task = tasks.get(id);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }
        task.displayTask();
    }

    @Override
    public void markCompleted(int id) {
        Task task = tasks.get(id);
        if (task == null) {
            System.out.println("Task not found.");
            return;
        }
        task.setCompleted(true);
        System.out.println("Task marked as completed.");
    }
}
