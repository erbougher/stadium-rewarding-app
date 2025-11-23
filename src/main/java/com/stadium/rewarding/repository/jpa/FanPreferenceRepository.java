package com.stadium.rewarding.repository.jpa;

import com.stadium.rewarding.entity.FanPreference;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FanPreferenceRepository extends JpaRepository<FanPreference, Long> {
    
    // Check if a fan with the same first and last name exists (case-insensitive)
    @Query("SELECT f FROM FanPreference f WHERE LOWER(f.firstName) = LOWER(?1) AND LOWER(f.lastName) = LOWER(?2)")
    Optional<FanPreference> findByFirstNameAndLastNameIgnoreCase(String firstName, String lastName);
    
    // Count preferences by preferred stand
    long countByPreferredStand(String preferredStand);
}