package com.agh.parking.controller;

import com.agh.parking.dto.floor.ParkingFloorFullDetails;
import com.agh.parking.dto.floor.ParkingFloorRequestDto;
import com.agh.parking.dto.floor.ParkingFloorResponseDto;
import com.agh.parking.service.ParkingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/floor")
@Validated
public class ParkingFloorController {

    private final ParkingService parkingService;

    public ParkingFloorController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    @PostMapping("/create")
    public ResponseEntity<ParkingFloorResponseDto> createFloor(@Valid @RequestBody ParkingFloorRequestDto parkingFloorRequestDto){
            return ResponseEntity.ok(parkingService.saveParkingFloor(parkingFloorRequestDto));
    }

    @GetMapping("/{lot_id}")
    public ResponseEntity<ParkingFloorFullDetails> findFloor(@Valid @PathVariable Long lot_id ){
        return ResponseEntity.ok(parkingService.getParkingFloor(lot_id));
    }

}
