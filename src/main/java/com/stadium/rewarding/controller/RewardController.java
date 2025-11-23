package com.stadium.rewarding.controller;

import com.stadium.rewarding.entity.SeatAllocation;
import com.stadium.rewarding.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class RewardController {

    @Autowired
    private RewardService rewardService;

    /**
     * Display the Reward Result page
     */
    @GetMapping("/reward-result")
    public String showRewardResult(Model model) {
        // Get all seat allocations sorted by preferred stand
        List<SeatAllocation> allocations = rewardService.getAllAllocations();
        
        // Add to model for display
        model.addAttribute("allocations", allocations);
        
        return "reward-result";
    }
}