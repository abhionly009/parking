package com.agh.parking.controller;

import com.agh.parking.dto.spot.LotSpotResponseDto;
import com.agh.parking.dto.spot.SpotRequestDto;
import com.agh.parking.service.SpotService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/spot")
public class ParkingSpotController {


    private final SpotService spotService;

    public ParkingSpotController(SpotService spotService) {
        this.spotService = spotService;
    }

    @PostMapping("/create")
    public ResponseEntity<LotSpotResponseDto> createSpot(@Valid @RequestBody SpotRequestDto requestDto){
       return ResponseEntity.ok(spotService.assignSpot(requestDto));
    }

    @GetMapping("/{floorId}/{lotId}")
    public ResponseEntity<LotSpotResponseDto> getAllSpotByLotId(@PathVariable Long floorId, @PathVariable Long lotId ){
        return ResponseEntity.ok(spotService.findAllSpot(floorId,lotId));
    }
}
