package com.team.valet_parking_backend.dto;

import lombok.Data;

@Data
public class ParkingRequestDto {

    private CustomerRequestDto customer;

    private VehicleRequestDto vehicle;

}