package com.servlet.Models;

import java.time.LocalDateTime;

public class Query {
    private int id;
    private String name;
    private String email;
    private String message;
    private boolean isArchived = false;   
    private LocalDateTime createdAt;
    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    
    public boolean getIsArchived() {
        return isArchived;
    }
    public void setId(boolean val) {
        this.isArchived = val;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime val) {
        this.createdAt = val;
    }
  
    public Query(int id, String name, String email, String message, boolean isArchived, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.message = message;
        this.isArchived = isArchived;
        this.createdAt = createdAt;
    }
}
	
