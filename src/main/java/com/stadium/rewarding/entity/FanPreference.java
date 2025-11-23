package com.stadium.rewarding.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "fan_preference", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"first_name", "last_name"}))
public class FanPreference {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long preferenceId;
    
    @Column(name = "first_name", nullable = false, length = 100)
    private String firstName;
    
    @Column(name = "last_name", nullable = false, length = 100)
    private String lastName;
    
    @Column(nullable = false, length = 255)
    private String email;
    
    @Column(nullable = false, length = 20)
    private String phone;
    
    @Column(name = "first_occupation", nullable = false, length = 3)
    private String firstOccupation;
    
    @Column(name = "preferred_stand", nullable = false, length = 10)
    private String preferredStand;
    
    @Column(name = "reservation_time", nullable = false)
    private LocalDateTime reservationTime;
    
    // Constructors
    public FanPreference() {}
    
    public FanPreference(String firstName, String lastName, String email, String phone, 
                        String firstOccupation, String preferredStand, LocalDateTime reservationTime) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.firstOccupation = firstOccupation;
        this.preferredStand = preferredStand;
        this.reservationTime = reservationTime;
    }
    
    // Getters and Setters
    public Long getPreferenceId() {
        return preferenceId;
    }
    
    public void setPreferenceId(Long preferenceId) {
        this.preferenceId = preferenceId;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getFirstOccupation() {
        return firstOccupation;
    }
    
    public void setFirstOccupation(String firstOccupation) {
        this.firstOccupation = firstOccupation;
    }
    
    public String getPreferredStand() {
        return preferredStand;
    }
    
    public void setPreferredStand(String preferredStand) {
        this.preferredStand = preferredStand;
    }
    
    public LocalDateTime getReservationTime() {
        return reservationTime;
    }
    
    public void setReservationTime(LocalDateTime reservationTime) {
        this.reservationTime = reservationTime;
    }
}