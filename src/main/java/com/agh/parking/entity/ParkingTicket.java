package com.agh.parking.entity;

import com.agh.parking.enums.SpotStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class ParkingTicket extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ticketId;

    private String vehicleRegistrationNumber;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parking_spot_id")
    private ParkingSpot parkingSpotId;

    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime entryTime;

    @Column(updatable = false)
    @UpdateTimestamp
    private LocalDateTime exitTime;

    private SpotStatus status;
}
