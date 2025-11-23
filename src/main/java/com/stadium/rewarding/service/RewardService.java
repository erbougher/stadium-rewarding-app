package com.stadium.rewarding.service;

import com.stadium.rewarding.config.StadiumConfiguration;
import com.stadium.rewarding.entity.FanPreference;
import com.stadium.rewarding.entity.SeatAllocation;
import com.stadium.rewarding.repository.jpa.FanPreferenceRepository;
import com.stadium.rewarding.repository.jpa.SeatAllocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class RewardService {

    @Autowired
    private FanPreferenceRepository fanPreferenceRepository;

    @Autowired
    private SeatAllocationRepository seatAllocationRepository;

    @Autowired
    private StadiumConfiguration stadiumConfiguration;

    @Transactional
    public List<SeatAllocation> processRewards() {
        // Step 1: Clear old results
        seatAllocationRepository.deleteAll();
        System.out.println("===== REWARD PROCESS STARTED =====");
        System.out.println("Cleared previous allocations");

        // Step 2: Get all fans from database
        List<FanPreference> allFans = fanPreferenceRepository.findAll();
        System.out.println("Total fans found: " + allFans.size());
        
        // Print each fan
        for (FanPreference fan : allFans) {
            System.out.println("Fan: " + fan.getFirstName() + " " + fan.getLastName() + 
                              " - Stand: " + fan.getPreferredStand() + 
                              " - Occupation: " + fan.getFirstOccupation() +
                              " - Time: " + fan.getReservationTime());
        }

        // Step 3: Separate fans by their preferred stand
        List<FanPreference> eastFans = new ArrayList<FanPreference>();
        List<FanPreference> westFans = new ArrayList<FanPreference>();
        List<FanPreference> southFans = new ArrayList<FanPreference>();
        List<FanPreference> northFans = new ArrayList<FanPreference>();

        for (FanPreference fan : allFans) {
            String stand = fan.getPreferredStand();
            if ("EAST".equals(stand)) {
                eastFans.add(fan);
            } else if ("WEST".equals(stand)) {
                westFans.add(fan);
            } else if ("SOUTH".equals(stand)) {
                southFans.add(fan);
            } else if ("NORTH".equals(stand)) {
                northFans.add(fan);
            }
        }

        System.out.println("\nFans by Stand:");
        System.out.println("EAST: " + eastFans.size());
        System.out.println("WEST: " + westFans.size());
        System.out.println("SOUTH: " + southFans.size());
        System.out.println("NORTH: " + northFans.size());

        // Step 4: Get available seats for each stand
        List<String> eastSeats = getSeatsForStand("EAST");
        List<String> westSeats = getSeatsForStand("WEST");
        List<String> southSeats = getSeatsForStand("SOUTH");
        List<String> northSeats = getSeatsForStand("NORTH");

        System.out.println("\nAvailable Seats:");
        System.out.println("EAST: " + eastSeats);
        System.out.println("WEST: " + westSeats);
        System.out.println("SOUTH: " + southSeats);
        System.out.println("NORTH: " + northSeats);

        // Step 5: Allocate seats for each stand
        List<SeatAllocation> allAllocations = new ArrayList<SeatAllocation>();

        System.out.println("\n----- ALLOCATING SEATS -----");
        
        List<SeatAllocation> eastAllocs = allocateEastStand(eastFans, eastSeats);
        System.out.println("EAST allocations: " + eastAllocs.size());
        allAllocations.addAll(eastAllocs);
        
        List<SeatAllocation> westAllocs = allocateWestStand(westFans, westSeats);
        System.out.println("WEST allocations: " + westAllocs.size());
        allAllocations.addAll(westAllocs);
        
        List<SeatAllocation> southAllocs = allocateSouthStand(southFans, southSeats);
        System.out.println("SOUTH allocations: " + southAllocs.size());
        allAllocations.addAll(southAllocs);
        
        List<SeatAllocation> northAllocs = allocateNorthStand(northFans, northSeats);
        System.out.println("NORTH allocations: " + northAllocs.size());
        allAllocations.addAll(northAllocs);

        // Step 6: Save to database
        System.out.println("\nSaving " + allAllocations.size() + " allocations to database...");
        List<SeatAllocation> savedAllocations = seatAllocationRepository.saveAll(allAllocations);
        
        System.out.println("Successfully saved: " + savedAllocations.size() + " allocations");
        System.out.println("\nFinal Results:");
        for (SeatAllocation allocation : savedAllocations) {
            System.out.println("  " + allocation.getFirstName() + " " + 
                              allocation.getLastName() + " -> " + 
                              allocation.getPreferredStand() + " - Seat: " + allocation.getSeat());
        }
        System.out.println("===== REWARD PROCESS COMPLETED =====\n");
        
        return savedAllocations;
    }

    /**
     * EAST STAND: First-Come-First-Served
     * Fans who registered earliest get seats first
     */
    private List<SeatAllocation> allocateEastStand(List<FanPreference> fans, List<String> seats) {
        // If no fans or no seats, return empty list
        if (fans.isEmpty() || seats.isEmpty()) {
            return new ArrayList<SeatAllocation>();
        }

        // Sort fans by reservation time (earliest first)
        fans.sort(Comparator.comparing(FanPreference::getReservationTime));

        // Give seats to fans in order
        return giveSeatsToFans(fans, seats);
    }

    /**
     * WEST STAND: First-Come-First-Served (same as East)
     */
    private List<SeatAllocation> allocateWestStand(List<FanPreference> fans, List<String> seats) {
        if (fans.isEmpty() || seats.isEmpty()) {
            return new ArrayList<SeatAllocation>();
        }

        // Sort by reservation time
        fans.sort(Comparator.comparing(FanPreference::getReservationTime));

        return giveSeatsToFans(fans, seats);
    }

    /**
     * SOUTH STAND: Completely Random
     * All fans have equal chance
     */
    private List<SeatAllocation> allocateSouthStand(List<FanPreference> fans, List<String> seats) {
        if (fans.isEmpty() || seats.isEmpty()) {
            return new ArrayList<SeatAllocation>();
        }

        // Shuffle fans randomly
        Collections.shuffle(fans);

        return giveSeatsToFans(fans, seats);
    }

    /**
     * NORTH STAND: Military Priority (Weighted Random)
     * 
     * SIMPLE EXPLANATION:
     * - Military fans: 80% chance (4 out of 5 chances)
     * - Other fans: 20% chance (1 out of 5 chances)
     * 
     * HOW WE DO IT:
     * 1. Put military fans in pool 4 times each
     * 2. Put other fans in pool 1 time each
     * 3. Mix the pool randomly
     * 4. Pick fans from pool (no repeats)
     */
    private List<SeatAllocation> allocateNorthStand(List<FanPreference> fans, List<String> seats) {
        if (fans.isEmpty() || seats.isEmpty()) {
            return new ArrayList<SeatAllocation>();
        }

        // Separate military and non-military fans
        List<FanPreference> militaryFans = new ArrayList<FanPreference>();
        List<FanPreference> otherFans = new ArrayList<FanPreference>();

        for (FanPreference fan : fans) {
            if ("MLT".equals(fan.getFirstOccupation())) {
                militaryFans.add(fan);
            } else {
                otherFans.add(fan);
            }
        }

        System.out.println("  NORTH - Military fans: " + militaryFans.size() + ", Other fans: " + otherFans.size());

        // Create the weighted pool
        List<FanPreference> weightedPool = new ArrayList<FanPreference>();

        // Add each military fan 4 times (80% weight)
        for (FanPreference militaryFan : militaryFans) {
            weightedPool.add(militaryFan);
            weightedPool.add(militaryFan);
            weightedPool.add(militaryFan);
            weightedPool.add(militaryFan);
        }

        // Add each other fan 1 time (20% weight)
        for (FanPreference otherFan : otherFans) {
            weightedPool.add(otherFan);
        }

        System.out.println("  NORTH - Weighted pool size: " + weightedPool.size());

        // Mix the pool randomly
        Collections.shuffle(weightedPool);

        // Pick unique fans (no duplicates)
        List<FanPreference> selectedFans = new ArrayList<FanPreference>();
        List<String> selectedFanNames = new ArrayList<String>();

        for (FanPreference fan : weightedPool) {
            String fanName = fan.getFirstName() + " " + fan.getLastName();

            // Check if we already selected this fan
            boolean alreadySelected = false;
            for (String name : selectedFanNames) {
                if (name.equals(fanName)) {
                    alreadySelected = true;
                    break;
                }
            }

            // If not selected yet, add them
            if (!alreadySelected) {
                selectedFans.add(fan);
                selectedFanNames.add(fanName);

                // Stop when we have enough fans
                if (selectedFans.size() >= seats.size()) {
                    break;
                }
            }
        }

        System.out.println("  NORTH - Selected fans: " + selectedFans.size());

        return giveSeatsToFans(selectedFans, seats);
    }

    /**
     * Helper method: Give seats to fans
     */
    private List<SeatAllocation> giveSeatsToFans(List<FanPreference> fans, List<String> seats) {
        List<SeatAllocation> allocations = new ArrayList<SeatAllocation>();

        // Figure out how many seats we can give
        int numSeatsToGive = fans.size();
        if (seats.size() < fans.size()) {
            numSeatsToGive = seats.size();
        }

        // Give seats one by one
        for (int i = 0; i < numSeatsToGive; i++) {
            FanPreference fan = fans.get(i);
            String seat = seats.get(i);

            // Create allocation record
            SeatAllocation allocation = new SeatAllocation(
                    fan.getFirstName(),
                    fan.getLastName(),
                    fan.getEmail(),
                    fan.getPhone(),
                    fan.getPreferredStand(),
                    seat
            );

            allocations.add(allocation);
        }

        return allocations;
    }

    /**
     * Get seats for a specific stand from configuration
     */
    private List<String> getSeatsForStand(String standName) {
        for (StadiumConfiguration.Stand stand : stadiumConfiguration.getStands()) {
            if (stand.getPosition().equals(standName)) {
            	return new ArrayList<String>(stand.getReservedSeats());
            }
        }
        return new ArrayList<String>();
    }

    /**
     * Get all allocations for display
     */
    public List<SeatAllocation> getAllAllocations() {
        return seatAllocationRepository.findAllByOrderByPreferredStandAsc();
    }
}