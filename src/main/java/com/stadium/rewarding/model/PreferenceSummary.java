package com.stadium.rewarding.model;

public class PreferenceSummary {
    private String standPosition;
    private int availableSeats;
    private int preferredSeats;
    private double discountPrice;
    private double estimatedEarnings;

    public PreferenceSummary(String standPosition, int availableSeats, int preferredSeats, 
                            double discountPrice) {
        this.standPosition = standPosition;
        this.availableSeats = availableSeats;
        this.preferredSeats = preferredSeats;
        this.discountPrice = discountPrice;
        this.estimatedEarnings = calculateEarnings();
    }

    private double calculateEarnings() {
        int seatsToCount = Math.min(preferredSeats, availableSeats);
        return seatsToCount * discountPrice;
    }

    // Getters and Setters
    public String getStandPosition() {
        return standPosition;
    }

    public void setStandPosition(String standPosition) {
        this.standPosition = standPosition;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public int getPreferredSeats() {
        return preferredSeats;
    }

    public void setPreferredSeats(int preferredSeats) {
        this.preferredSeats = preferredSeats;
        this.estimatedEarnings = calculateEarnings();
    }

    public double getDiscountPrice() {
        return discountPrice;
    }

    public void setDiscountPrice(double discountPrice) {
        this.discountPrice = discountPrice;
    }

    public double getEstimatedEarnings() {
        return estimatedEarnings;
    }

    public void setEstimatedEarnings(double estimatedEarnings) {
        this.estimatedEarnings = estimatedEarnings;
    }
}