package com.team.valet_parking_backend.dto;

import com.team.valet_parking_backend.enums.ParkingStatus;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ParkingResponseDto {

    private String ticketId;

    private String customerName;
    private String phoneNumber;

    private String vehicleNumber;

    private String parkingSlot;

    private ParkingStatus status;

    private String message;

}