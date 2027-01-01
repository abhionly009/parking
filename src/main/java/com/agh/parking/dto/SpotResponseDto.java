package com.agh.parking.dto;

import com.agh.parking.enums.SpotStatus;
import com.agh.parking.enums.VehicleType;

public record SpotResponseDto(
        String spot_number,
        Long parkingFloorId,
        VehicleType vehicleType,
        SpotStatus status,
        Long lotId,
        String lotName

        ) {
}
