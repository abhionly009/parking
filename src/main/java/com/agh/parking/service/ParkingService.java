package com.agh.parking.service;

import com.agh.parking.dto.floor.ParkingFloorFullDetails;
import com.agh.parking.dto.floor.ParkingFloorRequestDto;
import com.agh.parking.dto.floor.ParkingFloorResponseDto;
import com.agh.parking.entity.ParkingFloor;
import com.agh.parking.entity.ParkingLot;
import com.agh.parking.exception.ResourceNotFoundException;
import com.agh.parking.repository.ParkingFloorRepository;
import com.agh.parking.repository.ParkingLotRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ParkingService {

    private final ParkingFloorRepository parkingFloorRepository;

    private final ParkingLotRepository parkingLotRepository;

    public ParkingService(ParkingFloorRepository parkingFloorRepository, ParkingLotRepository parkingLotRepository) {
        this.parkingFloorRepository = parkingFloorRepository;
        this.parkingLotRepository = parkingLotRepository;
    }

    public ParkingFloorResponseDto saveParkingFloor(ParkingFloorRequestDto requestDto){

      ParkingLot parkingLot =  parkingLotRepository.findById(requestDto.parkingLotId()).orElseThrow(()->
                new ResourceNotFoundException("No Lot found with lot id" + requestDto.parkingLotId())
                );

        ParkingFloor parkingFloor = new ParkingFloor();
        parkingFloor.setFloorNumber(requestDto.floorNumber());
        parkingFloor.setParkingLot(parkingLot);

        ParkingFloor savedFloor = parkingFloorRepository.save(parkingFloor);
        return new ParkingFloorResponseDto(savedFloor.getId(),savedFloor.getFloorNumber());

    }

    public ParkingFloorFullDetails getParkingFloor(Long lotId){

        ParkingLot parkingLot =  parkingLotRepository.findById(lotId).orElseThrow(()->
                new ResourceNotFoundException("No Lot found with lot id " + lotId)
        );

        List<ParkingFloor> floors = parkingFloorRepository.findFloorByParkingLotId(lotId).orElseThrow(()->
                new ResourceNotFoundException("Floor not found with " +lotId )
                );
        List<ParkingFloorResponseDto> responseDtos = new ArrayList<>();

        for (ParkingFloor floor: floors){
            responseDtos.add(new ParkingFloorResponseDto(floor.getId(),floor.getFloorNumber()));
        }

        return new ParkingFloorFullDetails(parkingLot,responseDtos);
    }
}
