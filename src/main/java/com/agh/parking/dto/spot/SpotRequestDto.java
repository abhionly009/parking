package com.agh.parking.dto.spot;

import com.agh.parking.enums.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record SpotRequestDto(
        @NotBlank(message = "Spot number is required ")
        String spot_number,

        @Positive(message = "Parking lot is required")
        Long lotId,

        @Positive(message = "Parking Floor id should be positive")
        Long parkingFloorId,

        VehicleType vehicleType

) {
}
