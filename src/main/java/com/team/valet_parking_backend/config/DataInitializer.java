package com.team.valet_parking_backend.config;

import com.team.valet_parking_backend.entity.ParkingSlot;
import com.team.valet_parking_backend.repository.ParkingSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ParkingSlotRepository parkingSlotRepository;

    @Override
    public void run(String... args) {

        if (parkingSlotRepository.count() > 0)
            return;

        String[] zones = {"A", "B"};

        for (int floor = 1; floor <= 2; floor++) {

            for (String zone : zones) {

                for (int slot = 1; slot <= 10; slot++) {

                    ParkingSlot parkingSlot = ParkingSlot.builder()
                            .floor(floor)
                            .zone(zone)
                            .slotNumber(slot)
                            .displayName(
                                    "F" + floor + "-" + zone +
                                            String.format("%02d", slot)
                            )
                            .occupied(false)
                            .build();

                    parkingSlotRepository.save(parkingSlot);

                }
            }

        }

        System.out.println("Parking Slots Created Successfully.");

    }
}