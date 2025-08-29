package com.example.parking.web;

import com.example.parking.domain.ParkingSlot;
import com.example.parking.repo.ParkingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/parking")
public class ParkingController {
    private final ParkingRepository repository;

    public ParkingController(ParkingRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/slots")
    public List<ParkingSlot> getAvailable() {
        return repository.findByOccupiedFalse();
    }

    public static class BookRequest {
        public Long slotId;
        public String vehicleNumber;
    }

    @PostMapping("/book")
    public ResponseEntity<?> book(@RequestBody BookRequest req) {
        ParkingSlot slot = repository.findById(req.slotId).orElseThrow();
        if (slot.isOccupied()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Slot already occupied"));
        }
        slot.setOccupied(true);
        slot.setVehicleNumber(req.vehicleNumber);
        slot.setBookedAt(Instant.now());
        repository.save(slot);
        return ResponseEntity.ok(Map.of("status", "booked", "slotId", slot.getId()));
    }
}
