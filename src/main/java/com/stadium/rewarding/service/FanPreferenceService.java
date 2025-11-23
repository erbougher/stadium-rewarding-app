package com.stadium.rewarding.service;

import com.stadium.rewarding.config.StadiumConfiguration;
import com.stadium.rewarding.repository.jpa.FanPreferenceRepository;
import com.stadium.rewarding.entity.FanPreference;
import com.stadium.rewarding.model.PreferenceSummary;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FanPreferenceService {
    
    @Autowired
    private FanPreferenceRepository repository;
    
    @Autowired
    private StadiumConfiguration stadiumConfiguration;
    
    // Add a single fan preference
    @Transactional
    public void addPreference(FanPreference preference) {
        repository.save(preference);
    }
    
    // Import multiple preferences (replaces existing)
    @Transactional
    public void importPreferences(List<FanPreference> preferences) {
        repository.deleteAll();
        repository.saveAll(preferences);
    }
    
    // Import and append preferences (adds to existing)
    @Transactional
    public void importAndAppendPreferences(List<FanPreference> preferences) {
        repository.saveAll(preferences);
    }
    
    // Check if a fan with the same name already exists (case-insensitive)
    public boolean isDuplicateName(String firstName, String lastName) {
        Optional<FanPreference> existing = repository.findByFirstNameAndLastNameIgnoreCase(firstName, lastName);
        return existing.isPresent();
    }
    
    // Get all preferences
    public List<FanPreference> getAllPreferences() {
        return repository.findAll();
    }
    
    // Get preference summary (for display on Preference Page)
    public List<PreferenceSummary> getPreferenceSummary() {
        List<PreferenceSummary> summaries = new ArrayList<>();
        
        for (StadiumConfiguration.Stand stand : stadiumConfiguration.getStands()) {
            long preferredCount = repository.countByPreferredStand(stand.getPosition());
            
            PreferenceSummary summary = new PreferenceSummary(
                stand.getPosition(),
                stand.getAvailableSeats(),
                (int) preferredCount,
                stand.getDiscountPrice()
            );
            summaries.add(summary);
        }
        
        return summaries;
    }
}