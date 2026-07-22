package com.team.valet_parking_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "parking_slots")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer floor;

    private String zone;

    private Integer slotNumber;

    @Column(unique = true, nullable = false)
    private String displayName;

    @Builder.Default
    private Boolean occupied = false;

}