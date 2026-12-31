package com.agh.parking.repository;

import com.agh.parking.entity.ParkingTicket;
import com.agh.parking.enums.SpotStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<ParkingTicket,Long> {

    Optional<ParkingTicket> findByVehicleRegistrationNumberAndStatus(
            String registrationNumber,
            SpotStatus status
    );

    List<ParkingTicket> findByParkingSpotId(Long parkingSpotId);

    List<ParkingTicket> findByStatus(SpotStatus status);
}
