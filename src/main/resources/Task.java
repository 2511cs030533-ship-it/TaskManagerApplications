package com.example.task_manager;

public class Task {
    private Long id;
    private String title;
    private String description;
    private boolean completed;

    // Constructor
    public Task(Long id, String title, String description, boolean completed) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.completed = completed;
    }
    
    // Getter and Setters (IMPORTANT - for JSON conversion)
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getDescription(String description) {return description;}
    public void setDescription(String description) {this.description = description;}
    
    public boolean isCompleted() {return completed;}
    public void setCompleted(boolean completed) {this.completed = completed;}
}