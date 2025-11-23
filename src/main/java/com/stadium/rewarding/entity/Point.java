package com.stadium.rewarding.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Point {
    private String userName;
    private String taskName;
    private BigDecimal score;
    private String remark;
    private LocalDateTime createdDate;

    // Default constructor
    public Point() {
    }

    // Parameterized constructor
    public Point(String userName, String taskName, BigDecimal score, String remark, LocalDateTime createdDate) {
        this.userName = userName;
        this.taskName = taskName;
        this.score = score;
        this.remark = remark;
        this.createdDate = createdDate;
    }

    // Getters and Setters
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getTaskName() {
        return taskName;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "Point{" +
                "userName='" + userName + '\'' +
                ", taskName='" + taskName + '\'' +
                ", score=" + score +
                ", remark='" + remark + '\'' +
                ", createdDate=" + createdDate +
                '}';
    }
}