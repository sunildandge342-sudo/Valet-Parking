package com.team.valet_parking_backend.dto;

import lombok.Data;

@Data
public class VehicleRequestDto {

    private String vehicleNumber;
    private String brand;
    private String color;
    private String vehicleType;

}