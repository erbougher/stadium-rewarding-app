package com.stadium.rewarding.entity;

import java.time.LocalDateTime;

public class Task {
    private String taskName;
    private String taskType;
    private String taskDesc;
    private LocalDateTime createdDate;

    // Default constructor
    public Task() {
    }

    // Parameterized constructor
    public Task(String taskName, String taskType, String taskDesc, LocalDateTime createdDate) {
        this.taskName = taskName;
        this.taskType = taskType;
        this.taskDesc = taskDesc;
        this.createdDate = createdDate;
    }

    // Getters and Setters
    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public String getTaskDesc() {
        return taskDesc;
    }

    public void setTaskDesc(String taskDesc) {
        this.taskDesc = taskDesc;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "Task{" +
                "taskName='" + taskName + '\'' +
                ", taskType='" + taskType + '\'' +
                ", taskDesc='" + taskDesc + '\'' +
                ", createdDate=" + createdDate +
                '}';
    }
}