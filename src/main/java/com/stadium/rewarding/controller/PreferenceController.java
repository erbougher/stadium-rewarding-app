package com.stadium.rewarding.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.stadium.rewarding.entity.FanPreference;
import com.stadium.rewarding.model.PreferenceSummary;
import com.stadium.rewarding.service.FanPreferenceService;
import com.stadium.rewarding.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

@Controller
public class PreferenceController {

    @Autowired
    private FanPreferenceService fanPreferenceService;
    
    @Autowired
    private RewardService rewardService;
    
    private static final DateTimeFormatter DATE_TIME_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    @GetMapping("/")
    public String showPreferencePage(Model model) {
        List<PreferenceSummary> summaries = fanPreferenceService.getPreferenceSummary();
        model.addAttribute("summaries", summaries);
        return "preference";
    }
    
    // Handle Add button
    @PostMapping("/add")
    @ResponseBody
    public Map<String, Object> addPreference(@RequestBody Map<String, String> data) {
        Map<String, Object> response = new HashMap<>();
        List<String> errors = new ArrayList<>();
        
        // Validate all fields are present
        String firstName = data.get("firstName");
        String lastName = data.get("lastName");
        String email = data.get("email");
        String phone = data.get("phone");
        String firstOccupation = data.get("firstOccupation");
        String preferredStand = data.get("preferredStand");
        String reservationTimeStr = data.get("reservationTime");
        
        if (isEmpty(firstName)) errors.add("First Name is required");
        if (isEmpty(lastName)) errors.add("Last Name is required");
        if (isEmpty(email)) errors.add("Email is required");
        if (isEmpty(phone)) errors.add("Phone is required");
        if (isEmpty(firstOccupation)) errors.add("First Occupation is required");
        if (isEmpty(preferredStand)) errors.add("Preferred Stand is required");
        if (isEmpty(reservationTimeStr)) errors.add("Reservation Time is required");
        
        // Validate reservation time format
        LocalDateTime reservationTime = null;
        if (!isEmpty(reservationTimeStr)) {
            try {
                reservationTime = LocalDateTime.parse(reservationTimeStr, DATE_TIME_FORMATTER);
            } catch (DateTimeParseException e) {
                errors.add("Reservation Time must be in format: yyyy-MM-dd HH:mm:ss.SSS");
            }
        }
        
        // Check for duplicate name (case-insensitive)
        if (!isEmpty(firstName) && !isEmpty(lastName)) {
            if (fanPreferenceService.isDuplicateName(firstName, lastName)) {
                errors.add("A fan with the name " + firstName + " " + lastName + " already exists");
            }
        }
        
        if (!errors.isEmpty()) {
            response.put("success", false);
            response.put("errors", errors);
            return response;
        }
        
        // Save to database
        FanPreference preference = new FanPreference(
            firstName, lastName, email, phone, firstOccupation, preferredStand, reservationTime
        );
        fanPreferenceService.addPreference(preference);
        
        response.put("success", true);
        response.put("message", "Preference added successfully");
        return response;
    }
    
    // Handle Import button - parse JSON file
    @PostMapping("/import")
    @ResponseBody
    public Map<String, Object> importPreferences(@RequestParam("file") MultipartFile file) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Read JSON file
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            
            FanPreference[] preferences = mapper.readValue(file.getBytes(), FanPreference[].class);
            List<FanPreference> preferenceList = Arrays.asList(preferences);
            
            // Check for duplicates within the file
            List<String> duplicates = findDuplicatesInList(preferenceList);
            
            if (!duplicates.isEmpty()) {
                response.put("success", false);
                response.put("errors", duplicates);
                return response;
            }
            
            // Return data for preview (will be saved when user clicks Submit in popup)
            response.put("success", true);
            response.put("data", preferenceList);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("errors", Arrays.asList("Error reading file: " + e.getMessage()));
        }
        
        return response;
    }
    
    // Handle Import Submit (from popup)
    @PostMapping("/import/submit")
    @ResponseBody
    public Map<String, Object> submitImport(@RequestBody List<FanPreference> preferences) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            fanPreferenceService.importPreferences(preferences);
            response.put("success", true);
            response.put("message", "Preferences imported successfully");
        } catch (Exception e) {
            response.put("success", false);
            response.put("errors", Arrays.asList("Error saving preferences: " + e.getMessage()));
        }
        
        return response;
    }
    
    // Handle Import and Append button
    @PostMapping("/import-append")
    @ResponseBody
    public Map<String, Object> importAndAppendPreferences(@RequestParam("file") MultipartFile file) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.registerModule(new JavaTimeModule());
            
            FanPreference[] preferences = mapper.readValue(file.getBytes(), FanPreference[].class);
            List<FanPreference> preferenceList = Arrays.asList(preferences);
            
            // Check for duplicates within the file
            List<String> duplicates = findDuplicatesInList(preferenceList);
            
            // Check for duplicates with existing database records
            for (FanPreference pref : preferenceList) {
                if (fanPreferenceService.isDuplicateName(pref.getFirstName(), pref.getLastName())) {
                    duplicates.add(pref.getFirstName() + " " + pref.getLastName());
                }
            }
            
            if (!duplicates.isEmpty()) {
                response.put("success", false);
                response.put("errors", duplicates);
                return response;
            }
            
            response.put("success", true);
            response.put("data", preferenceList);
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("errors", Arrays.asList("Error reading file: " + e.getMessage()));
        }
        
        return response;
    }
    
    // Handle Import and Append Submit
    @PostMapping("/import-append/submit")
    @ResponseBody
    public Map<String, Object> submitImportAndAppend(@RequestBody List<FanPreference> preferences) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            fanPreferenceService.importAndAppendPreferences(preferences);
            response.put("success", true);
            response.put("message", "Preferences imported and appended successfully");
        } catch (Exception e) {
            response.put("success", false);
            response.put("errors", Arrays.asList("Error saving preferences: " + e.getMessage()));
        }
        
        return response;
    }
    
    // Handle Reward button - Process seat allocations
    @PostMapping("/reward")
    @ResponseBody
    public Map<String, Object> processReward() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            rewardService.processRewards();
            response.put("success", true);
            response.put("message", "Rewards processed successfully");
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Error: " + e.getMessage());
        }
        
        return response;
    }
    
    // Helper methods
    private boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    private List<String> findDuplicatesInList(List<FanPreference> preferences) {
        Set<String> seen = new HashSet<>();
        List<String> duplicates = new ArrayList<>();
        
        for (FanPreference pref : preferences) {
            String key = (pref.getFirstName() + " " + pref.getLastName()).toLowerCase();
            if (seen.contains(key)) {
                if (!duplicates.contains(pref.getFirstName() + " " + pref.getLastName())) {
                    duplicates.add(pref.getFirstName() + " " + pref.getLastName());
                }
            }
            seen.add(key);
        }
        
        return duplicates;
    }
}