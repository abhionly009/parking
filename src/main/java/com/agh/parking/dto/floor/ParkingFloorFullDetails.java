package com.agh.parking.dto.floor;

import com.agh.parking.entity.ParkingLot;

import java.util.List;

public record ParkingFloorFullDetails(
        ParkingLot parkingLot,
        List<ParkingFloorResponseDto> floor

) {
}
