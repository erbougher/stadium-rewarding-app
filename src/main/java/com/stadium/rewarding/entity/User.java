package com.stadium.rewarding.entity;

import java.time.LocalDateTime;

public class User {
    private String userName;
    private LocalDateTime createdDate;
    private String status;

    // Default constructor
    public User() {
    }

    // Parameterized constructor
    public User(String userName, LocalDateTime createdDate, String status) {
        this.userName = userName;
        this.createdDate = createdDate;
        this.status = status;
    }

    // Getters and Setters
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "User{" +
                "userName='" + userName + '\'' +
                ", createdDate=" + createdDate +
                ", status='" + status + '\'' +
                '}';
    }
}