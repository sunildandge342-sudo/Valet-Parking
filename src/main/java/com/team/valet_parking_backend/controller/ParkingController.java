package com.team.valet_parking_backend.controller;

import com.team.valet_parking_backend.dto.DashboardResponseDto;
import com.team.valet_parking_backend.dto.ParkingRequestDto;
import com.team.valet_parking_backend.dto.ParkingResponseDto;
import com.team.valet_parking_backend.service.ParkingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parking")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ParkingController {

    private final ParkingService parkingService;

    @GetMapping("/dashboard")
    public DashboardResponseDto getDashboard() {

        return parkingService.getDashboard();

    }

    @PostMapping("/register")
    public ParkingResponseDto registerVehicle(
            @RequestBody ParkingRequestDto request) {

        return parkingService.registerVehicle(request);
    }

    @PutMapping("/{ticketId}/park")
    public ParkingResponseDto parkVehicle(
            @PathVariable String ticketId) {

        return parkingService.parkVehicle(ticketId);
    }

    @PutMapping("/{ticketId}/request")
    public ParkingResponseDto requestVehicle(
            @PathVariable String ticketId) {

        return parkingService.requestVehicle(ticketId);
    }

    @PutMapping("/{ticketId}/ready")
    public ParkingResponseDto readyVehicle(
            @PathVariable String ticketId) {

        return parkingService.readyVehicle(ticketId);
    }

    @PutMapping("/{ticketId}/deliver")
    public ParkingResponseDto deliverVehicle(
            @PathVariable String ticketId) {

        return parkingService.deliverVehicle(ticketId);
    }

    @GetMapping("/{ticketId}")
    public ParkingResponseDto getTicket(
            @PathVariable String ticketId) {

        return parkingService.getTicket(ticketId);

    }

    @GetMapping("/active")
    public List<ParkingResponseDto> getActiveVehicles() {

        return parkingService.getAllActiveVehicles();

    }

    @GetMapping("/delivered")
    public List<ParkingResponseDto> getDeliveredVehicles() {

        return parkingService.getDeliveredVehicles();

    }



}