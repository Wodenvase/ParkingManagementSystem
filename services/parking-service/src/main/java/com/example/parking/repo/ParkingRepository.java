package com.example.parking.repo;

import com.example.parking.domain.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ParkingRepository extends JpaRepository<ParkingSlot, Long> {
    List<ParkingSlot> findByOccupiedFalse();
}
