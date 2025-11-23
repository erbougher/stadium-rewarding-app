package com.stadium.rewarding.service;

import com.stadium.rewarding.entity.Point;
import com.stadium.rewarding.entity.Task;
import com.stadium.rewarding.entity.User;
import com.stadium.rewarding.model.PointView;
import com.stadium.rewarding.repository.mybatis.PointRepository;
import com.stadium.rewarding.repository.mybatis.TaskRepository;
import com.stadium.rewarding.repository.mybatis.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import com.stadium.rewarding.repository.mybatis.PointRepository;
import com.stadium.rewarding.repository.mybatis.TaskRepository;
import com.stadium.rewarding.repository.mybatis.UserRepository;
@Service
public class PointService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private PointRepository pointRepository;

    /**
     * Returns a list of PointView objects for all users and tasks.
     * If a user-task combination doesn't exist in t_point table, 
     * it generates a record with score 0.0
     */
    public List<PointView> getAllPoints() {
        List<PointView> pointViews = new ArrayList<>();
        
        // Get all users and tasks
        List<User> users = userRepository.findAll();
        List<Task> tasks = taskRepository.findTasks();
        
        // For each user and task combination
        for (User user : users) {
            for (Task task : tasks) {
                // Check if point exists
                Point point = pointRepository.getPointByUserAndTask(
                    user.getUserName(), 
                    task.getTaskName()
                );
                
                PointView pointView = new PointView();
                pointView.setUserName(user.getUserName());
                pointView.setTaskName(task.getTaskName());
                pointView.setTaskType(task.getTaskType());
                pointView.setDesc(task.getTaskDesc());
                
                if (point != null) {
                    // Point exists - use actual data
                    pointView.setScore(point.getScore());
                    pointView.setRemark(point.getRemark());
                    pointView.setDate(point.getCreatedDate());
                } else {
                    // Point doesn't exist - default to 0.0
                    pointView.setScore(BigDecimal.ZERO);
                    pointView.setRemark("N/A");
                    pointView.setDate(task.getCreatedDate());
                }
                
                pointViews.add(pointView);
            }
        }
        
        return pointViews;
    }

    /**
     * Get all points that actually exist in the database
     */
    public List<Point> getExistingPoints() {
        return pointRepository.findPoints();
    }

    /**
     * Add or update a point
     */
    public void savePoint(Point point) {
        Point existing = pointRepository.getPointByUserAndTask(
            point.getUserName(), 
            point.getTaskName()
        );
        
        if (existing != null) {
            pointRepository.updatePoint(point);
        } else {
            pointRepository.insertPoint(point);
        }
    }

    /**
     * Delete a point
     */
    public void deletePoint(String userName, String taskName) {
        pointRepository.deletePoint(userName, taskName);
    }
}