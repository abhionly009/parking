package com.agh.parking.dto.floor;

import jakarta.validation.constraints.Positive;

public record ParkingFloorRequestDto(
        @Positive(message = "Floor number should be positive")
        Long floorNumber,

        @Positive(message = "Parking lot id should be positive")
        Long parkingLotId

) {
}
