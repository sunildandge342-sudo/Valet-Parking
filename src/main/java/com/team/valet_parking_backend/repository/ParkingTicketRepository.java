package com.team.valet_parking_backend.repository;

import com.team.valet_parking_backend.entity.ParkingTicket;
import com.team.valet_parking_backend.enums.ParkingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParkingTicketRepository extends JpaRepository<ParkingTicket, Long> {

    Optional<ParkingTicket> findByTicketId(String ticketId);

    List<ParkingTicket> findByStatus(ParkingStatus status);

}