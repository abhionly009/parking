package com.agh.parking.entity;

import com.agh.parking.enums.SpotStatus;
import com.agh.parking.enums.VehicleType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Setter
@NoArgsConstructor
@Getter
public class ParkingSpot extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "parking_spot_id")
    private Long id;

    private String spotNumber;

    @Enumerated(EnumType.STRING)
    private VehicleType spotType;

    @Enumerated(EnumType.STRING)
    private SpotStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "floor_id")
    private ParkingFloor floor;


}
