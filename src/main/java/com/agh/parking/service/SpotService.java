package com.agh.parking.service;

import com.agh.parking.dto.SpotRequestDto;
import com.agh.parking.dto.SpotResponseDto;
import com.agh.parking.entity.ParkingFloor;
import com.agh.parking.entity.ParkingLot;
import com.agh.parking.entity.ParkingSpot;
import com.agh.parking.enums.SpotStatus;
import com.agh.parking.exception.ResourceNotFoundException;
import com.agh.parking.repository.ParkingFloorRepository;
import com.agh.parking.repository.ParkingLotRepository;
import com.agh.parking.repository.ParkingSpotRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Service
public class SpotService {

    private final ParkingSpotRepository parkingSpotRepository;

    private final ParkingFloorRepository parkingFloorRepository;

    private final ParkingLotRepository parkingLotRepository;

    public SpotService(ParkingSpotRepository parkingSpotRepository, ParkingFloorRepository parkingFloorRepository, ParkingLotRepository parkingLotRepository) {
        this.parkingSpotRepository = parkingSpotRepository;
        this.parkingFloorRepository = parkingFloorRepository;
        this.parkingLotRepository = parkingLotRepository;
    }


    public SpotResponseDto assignSpot(SpotRequestDto spotRequestDto){

        ParkingSpot parkingSpot = new ParkingSpot();
        ParkingSpot savedSpot;
        ParkingLot parkingLot = parkingLotRepository.findById(spotRequestDto.lotId())
                .orElseThrow(()->new ResourceNotFoundException("No Lot Found by id "+ spotRequestDto.lotId()));

        Stream<ParkingFloor> parkingFloorStream = parkingLot.getFloors().stream().filter(parkingFloor -> parkingFloor.getId() == spotRequestDto.parkingFloorId());
        Optional<ParkingFloor> any = parkingFloorStream.findAny();

        boolean floorExistByIb = parkingLot.getFloors().stream().anyMatch(parkingFloor -> parkingFloor.getId() == spotRequestDto.parkingFloorId());

        if (floorExistByIb){
            parkingSpot.setSpotNumber(spotRequestDto.spot_number());
            parkingSpot.setSpotType(spotRequestDto.vehicleType());
            parkingSpot.setFloor(any.get());
            parkingSpot.setStatus(SpotStatus.AVAIlABLE);
            savedSpot = parkingSpotRepository.save(parkingSpot);
        }else {
            throw new ResourceNotFoundException(" No floor found in lot with this floor Id " + spotRequestDto.parkingFloorId());
        }


        return new SpotResponseDto(savedSpot.getSpotNumber(),
                savedSpot.getFloor().getId(),
                savedSpot.getSpotType(),
                savedSpot.getStatus(),
                savedSpot.getFloor().getParkingLot().getId(),
                savedSpot.getFloor().getParkingLot().getName()
        );

    }

    public List<ParkingSpot> findAllSpot(){

       return parkingSpotRepository.findAll();
    }
}
