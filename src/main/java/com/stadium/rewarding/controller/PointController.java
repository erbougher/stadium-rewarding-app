package com.stadium.rewarding.controller;

import com.stadium.rewarding.entity.Point;
import com.stadium.rewarding.model.PointView;
import com.stadium.rewarding.service.PointService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/points")
public class PointController {

    @Autowired
    private PointService pointService;

    /**
     * Display the point system page
     */
    @GetMapping
    public String showPointsPage(Model model) {
        List<PointView> points = pointService.getAllPoints();
        model.addAttribute("points", points);
        return "points";
    }

    /**
     * Save a point (add or update)
     */
    @PostMapping("/save")
    @ResponseBody
    public Map<String, Object> savePoint(@RequestBody Map<String, String> data) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            String userName = data.get("userName");
            String taskName = data.get("taskName");
            BigDecimal score = new BigDecimal(data.get("score"));
            String remark = data.get("remark");
            
            Point point = new Point();
            point.setUserName(userName);
            point.setTaskName(taskName);
            point.setScore(score);
            point.setRemark(remark);
            point.setCreatedDate(LocalDateTime.now());
            
            pointService.savePoint(point);
            
            response.put("success", true);
            response.put("message", "Point saved successfully");
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
        }
        
        return response;
    }

    /**
     * Delete a point
     */
    @DeleteMapping("/delete")
    @ResponseBody
    public Map<String, Object> deletePoint(@RequestParam String userName, 
                                           @RequestParam String taskName) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            pointService.deletePoint(userName, taskName);
            response.put("success", true);
            response.put("message", "Point deleted successfully");
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
        }
        
        return response;
    }

    /**
     * Get all points as JSON (for AJAX requests)
     */
    @GetMapping("/list")
    @ResponseBody
    public List<PointView> getAllPoints() {
        return pointService.getAllPoints();
    }
}