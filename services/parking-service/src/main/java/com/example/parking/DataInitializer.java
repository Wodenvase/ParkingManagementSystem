package com.example.parking;

import com.example.parking.domain.ParkingSlot;
import com.example.parking.repo.ParkingRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedData(ParkingRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                for (int i = 1; i <= 5; i++) {
                    ParkingSlot slot = new ParkingSlot();
                    slot.setZone(i <= 2 ? "premium" : "standard");
                    slot.setOccupied(false);
                    repository.save(slot);
                }
            }
        };
    }
}
