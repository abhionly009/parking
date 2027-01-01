package com.agh.parking.dto.booking;

import com.agh.parking.entity.Vehicle;

public record BookingSpotRequestDto(
        String vehicleRegistrationNumber,
        Long parkingSpotId,
        Long floorId
) {
}
