package com.team.valet_parking_backend.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DashboardResponseDto {

    private long totalVehicles;

    private long parking;

    private long parked;

    private long requested;

    private long ready;

    private long delivered;

    private long totalSlots;

    private long occupiedSlots;

    private long availableSlots;

}