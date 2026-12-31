package com.agh.parking.controller;

import com.agh.parking.dto.LotRequestDto;
import com.agh.parking.dto.LotResponseDto;
import com.agh.parking.service.LotService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lot")
@Validated
public class ParkingLotController {

    private final LotService lotService;

    public ParkingLotController(LotService lotService) {
        this.lotService = lotService;
    }

    @PostMapping("/create")
    public ResponseEntity<LotResponseDto> createLot(@Valid @RequestBody LotRequestDto requestDto){

       return ResponseEntity.ok(lotService.saveLot(requestDto));
    }

    @GetMapping("/{lotId}")
    public ResponseEntity<LotResponseDto> getLot(@Positive(message = " Lot Id should be positive ")  @PathVariable Long lotId){
        return ResponseEntity.ok(lotService.getParkingLot(lotId));
    }
}
