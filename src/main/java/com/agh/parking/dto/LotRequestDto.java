package com.agh.parking.dto;

import jakarta.validation.constraints.NotBlank;

public record LotRequestDto(
        @NotBlank(message = "Parking lot name is required")
        String name,

        @NotBlank(message = "Parking address is required")
        String address
) {
}
