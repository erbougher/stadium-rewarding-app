package com.stadium.rewarding.repository.jpa;

import com.stadium.rewarding.entity.SeatAllocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatAllocationRepository extends JpaRepository<SeatAllocation, Long> {
    
    // Find all allocations ordered by preferred stand
    List<SeatAllocation> findAllByOrderByPreferredStandAsc();
}