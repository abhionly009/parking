package com.agh.parking.dto.spot;

import com.agh.parking.dto.LotResponseDto;

import java.util.List;

public record LotSpotResponseDto(
        LotResponseDto parkingSpaceInfo,
        List<SpotResponseDto> allTheSpots

) {
}
