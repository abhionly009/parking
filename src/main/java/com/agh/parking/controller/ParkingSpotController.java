package com.agh.parking.controller;

import com.agh.parking.dto.SpotRequestDto;
import com.agh.parking.dto.SpotResponseDto;
import com.agh.parking.entity.ParkingSpot;
import com.agh.parking.service.SpotService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spot")
public class ParkingSpotController {


    private final SpotService spotService;

    public ParkingSpotController(SpotService spotService) {
        this.spotService = spotService;
    }

    @PostMapping("/create")
    public ResponseEntity<SpotResponseDto> createSpot(@Valid @RequestBody SpotRequestDto requestDto){
       return ResponseEntity.ok(spotService.assignSpot(requestDto));
    }

    @GetMapping("/")
    public ResponseEntity<List<ParkingSpot>> getAllSpotByLotId( ){
        return ResponseEntity.ok(spotService.findAllSpot());
    }
}
