package com.stadium.rewarding.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PointView {
    private String userName;
    private String taskName;
    private String taskType;
    private BigDecimal score;
    private String remark;
    private LocalDateTime date;
    private String desc;

    // Default constructor
    public PointView() {
    }

    // Parameterized constructor
    public PointView(String userName, String taskName, String taskType, BigDecimal score, 
                     String remark, LocalDateTime date, String desc) {
        this.userName = userName;
        this.taskName = taskName;
        this.taskType = taskType;
        this.score = score;
        this.remark = remark;
        this.date = date;
        this.desc = desc;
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

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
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

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    @Override
    public String toString() {
        return "PointView{" +
                "userName='" + userName + '\'' +
                ", taskName='" + taskName + '\'' +
                ", taskType='" + taskType + '\'' +
                ", score=" + score +
                ", remark='" + remark + '\'' +
                ", date=" + date +
                ", desc='" + desc + '\'' +
                '}';
    }
}