package com.First;

public class Task {
    private int id;
    private String title;
    private boolean completed;
    private Category category;

    public Task() {
    }

    public Task(int id, String title, Category category) {
        this.id = id;
        this.title = title;
        this.completed = false;
        this.category = category;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void displayTask() {
        String status = completed ? "[DONE]" : "[PENDING]";
        System.out.println("ID: " + id + " | " + status + " | [" + category + "] " + title);
    }
}
