package com.agh.parking.repository;

import com.agh.parking.entity.ParkingFloor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ParkingFloorRepository extends JpaRepository<ParkingFloor, Long> {

    Optional<List<ParkingFloor>> findFloorByParkingLotId(Long parkingLotId );
}