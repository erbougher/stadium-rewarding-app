package com.stadium.rewarding.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "stadium")
public class StadiumConfiguration {
    
    private List<Stand> stands;

    public List<Stand> getStands() {
        return stands;
    }

    public void setStands(List<Stand> stands) {
        this.stands = stands;
    }

    public static class Stand {
        private String position;
        private int availableSeats;
        private double discountPrice;
        private List<String> reservedSeats;  // ✅ Changed from String to List<String>

        // Getters and Setters
        public String getPosition() {
            return position;
        }

        public void setPosition(String position) {
            this.position = position;
        }

        public int getAvailableSeats() {
            return availableSeats;
        }

        public void setAvailableSeats(int availableSeats) {
            this.availableSeats = availableSeats;
        }

        public double getDiscountPrice() {
            return discountPrice;
        }

        public void setDiscountPrice(double discountPrice) {
            this.discountPrice = discountPrice;
        }

        public List<String> getReservedSeats() {  // ✅ Changed return type
            return reservedSeats;
        }

        public void setReservedSeats(List<String> reservedSeats) {  // ✅ Changed parameter type
            this.reservedSeats = reservedSeats;
        }
    }
}