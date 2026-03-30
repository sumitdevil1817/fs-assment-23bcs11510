package com.example.todo.model;

public class Todo {
    private Integer id;
    private String title;
    private String describe;
    private boolean status;

    public Todo() {
    }

    public Todo(Integer id, String title, String describe, boolean status) {
        this.id = id;
        this.title = title;
        this.describe = describe;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescribe() {
        return describe;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}
