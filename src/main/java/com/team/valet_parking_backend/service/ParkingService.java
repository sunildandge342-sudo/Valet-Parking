package com.team.valet_parking_backend.service;

import com.team.valet_parking_backend.dto.*;
import com.team.valet_parking_backend.entity.*;
import com.team.valet_parking_backend.enums.ParkingStatus;
import com.team.valet_parking_backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ParkingService {

    private final CustomerRepository customerRepository;
    private final VehicleRepository vehicleRepository;
    private final ParkingSlotRepository parkingSlotRepository;
    private final ParkingTicketRepository parkingTicketRepository;
    private String phoneNumber;

    // ========================= REGISTER =========================

    public ParkingResponseDto registerVehicle(ParkingRequestDto request) {

        validateContact(request.getCustomer());

        Customer customer = getOrCreateCustomer(request.getCustomer());

        Vehicle vehicle = getOrCreateVehicle(request.getVehicle());

        ParkingSlot slot = allocateParkingSlot();
        slot.setOccupied(true);
        parkingSlotRepository.save(slot);

        ParkingTicket ticket = ParkingTicket.builder()
                .ticketId(generateTicketId())
                .customer(customer)
                .vehicle(vehicle)
                .parkingSlot(slot)
                .status(ParkingStatus.PARKING)
                .receivedAt(LocalDateTime.now())
                .build();

        parkingTicketRepository.save(ticket);

        return buildResponse(ticket, "Vehicle Registered Successfully");
    }

    // ========================= PARK =========================

    public ParkingResponseDto parkVehicle(String ticketId) {

        ParkingTicket ticket = findTicket(ticketId);

        validateStatus(ticket, ParkingStatus.PARKING);

        ticket.setStatus(ParkingStatus.PARKED);
        ticket.setParkedAt(LocalDateTime.now());

        parkingTicketRepository.save(ticket);

        return buildResponse(ticket, "Vehicle Parked Successfully");
    }

    // ========================= REQUEST =========================

    public ParkingResponseDto requestVehicle(String ticketId) {

        ParkingTicket ticket = findTicket(ticketId);

        validateStatus(ticket, ParkingStatus.PARKED);

        ticket.setStatus(ParkingStatus.REQUESTED);
        ticket.setRequestedAt(LocalDateTime.now());

        parkingTicketRepository.save(ticket);

        return buildResponse(ticket, "Vehicle Requested");
    }

    // ========================= READY =========================

    public ParkingResponseDto readyVehicle(String ticketId) {

        ParkingTicket ticket = findTicket(ticketId);

        validateStatus(ticket, ParkingStatus.REQUESTED);

        ticket.setStatus(ParkingStatus.READY);
        ticket.setReadyAt(LocalDateTime.now());

        parkingTicketRepository.save(ticket);

        return buildResponse(ticket, "Vehicle Ready");
    }

    // ========================= DELIVER =========================

    public ParkingResponseDto deliverVehicle(String ticketId) {

        ParkingTicket ticket = findTicket(ticketId);

        validateStatus(ticket, ParkingStatus.READY);

        ticket.setStatus(ParkingStatus.DELIVERED);
        ticket.setDeliveredAt(LocalDateTime.now());

        ParkingSlot slot = ticket.getParkingSlot();
        slot.setOccupied(false);

        parkingSlotRepository.save(slot);
        parkingTicketRepository.save(ticket);

        return buildResponse(ticket, "Vehicle Delivered");
    }

    // ========================= GET TICKET =========================

    public ParkingResponseDto getTicket(String ticketId) {

        ParkingTicket ticket = findTicket(ticketId);

        return buildResponse(ticket, "Ticket Found");
    }

    // ========================= ACTIVE VEHICLES =========================

    public List<ParkingResponseDto> getAllActiveVehicles() {

        return parkingTicketRepository.findAll()
                .stream()
                .filter(ticket -> ticket.getStatus() != ParkingStatus.DELIVERED)
                .map(ticket -> buildResponse(ticket, ""))
                .toList();
    }

    // ========================= DELIVERED VEHICLES =========================

    public List<ParkingResponseDto> getDeliveredVehicles() {

        return parkingTicketRepository.findByStatus(ParkingStatus.DELIVERED)
                .stream()
                .map(ticket -> buildResponse(ticket, ""))
                .toList();
    }

    // ========================= PRIVATE METHODS =========================

    private ParkingTicket findTicket(String ticketId) {

        return parkingTicketRepository.findByTicketId(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket Not Found"));
    }

    private void validateStatus(ParkingTicket ticket,
                                ParkingStatus expectedStatus) {

        if (ticket.getStatus() != expectedStatus) {
            throw new RuntimeException(
                    "Vehicle must be in " + expectedStatus + " state."
            );
        }
    }

    private ParkingResponseDto buildResponse(ParkingTicket ticket, String message) {

        return ParkingResponseDto.builder()
                .ticketId(ticket.getTicketId())
                .customerName(ticket.getCustomer().getName())
                .phoneNumber(ticket.getCustomer().getMobile())
                .vehicleNumber(ticket.getVehicle().getVehicleNumber())
                .parkingSlot(ticket.getParkingSlot().getDisplayName())
                .status(ticket.getStatus())
                .message(message)
                .build();
    }

    private String generateTicketId() {

        String date = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        long count = parkingTicketRepository.count() + 1;

        return "VP-" + date + "-" + String.format("%04d", count);
    }

    private void validateContact(CustomerRequestDto customer) {

        boolean hasMobile = customer.getMobile() != null &&
                !customer.getMobile().isBlank();

        boolean hasEmail = customer.getEmail() != null &&
                !customer.getEmail().isBlank();

        if (!hasMobile && !hasEmail) {
            throw new RuntimeException("Either Mobile or Email is required.");
        }
    }

    private Customer getOrCreateCustomer(CustomerRequestDto dto) {

        if (dto.getMobile() != null && !dto.getMobile().isBlank()) {

            return customerRepository.findByMobile(dto.getMobile())
                    .orElseGet(() ->
                            customerRepository.save(
                                    Customer.builder()
                                            .name(dto.getName())
                                            .mobile(dto.getMobile())
                                            .email(dto.getEmail())
                                            .build()));
        }

        return customerRepository.findByEmail(dto.getEmail())
                .orElseGet(() ->
                        customerRepository.save(
                                Customer.builder()
                                        .name(dto.getName())
                                        .mobile(dto.getMobile())
                                        .email(dto.getEmail())
                                        .build()));
    }

    private Vehicle getOrCreateVehicle(VehicleRequestDto dto) {

        return vehicleRepository.findByVehicleNumber(dto.getVehicleNumber())
                .orElseGet(() ->
                        vehicleRepository.save(
                                Vehicle.builder()
                                        .vehicleNumber(dto.getVehicleNumber())
                                        .brand(dto.getBrand())
                                        .color(dto.getColor())
                                        .vehicleType(dto.getVehicleType())
                                        .build()));
    }

    private ParkingSlot allocateParkingSlot() {

        return parkingSlotRepository.findByOccupiedFalse()
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("No Parking Slot Available"));
    }
    public DashboardResponseDto getDashboard() {

        List<ParkingTicket> tickets = parkingTicketRepository.findAll();

        long totalVehicles = tickets.size();

        long parking = tickets.stream()
                .filter(ticket -> ticket.getStatus() == ParkingStatus.PARKING)
                .count();

        long parked = tickets.stream()
                .filter(ticket -> ticket.getStatus() == ParkingStatus.PARKED)
                .count();

        long requested = tickets.stream()
                .filter(ticket -> ticket.getStatus() == ParkingStatus.REQUESTED)
                .count();

        long ready = tickets.stream()
                .filter(ticket -> ticket.getStatus() == ParkingStatus.READY)
                .count();

        long delivered = tickets.stream()
                .filter(ticket -> ticket.getStatus() == ParkingStatus.DELIVERED)
                .count();

        // Total parking slots available in the system
        long totalSlots = parkingSlotRepository.count();

        // Only PARKED vehicles occupy a parking slot
        long occupiedSlots = parked;

        // Remaining available slots
        long availableSlots = totalSlots - occupiedSlots;

        return DashboardResponseDto.builder() 
                .totalVehicles(totalVehicles)
                .parking(parking)
                .parked(parked)
                .requested(requested)
                .ready(ready)
                .delivered(delivered)
                .totalSlots(totalSlots)
                .occupiedSlots(occupiedSlots)
                .availableSlots(availableSlots)
                .build();
    }


}