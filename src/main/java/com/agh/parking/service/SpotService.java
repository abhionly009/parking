package com.agh.parking.service;

import com.agh.parking.dto.LotResponseDto;
import com.agh.parking.dto.spot.LotSpotResponseDto;
import com.agh.parking.dto.spot.SpotRequestDto;
import com.agh.parking.dto.spot.SpotResponseDto;
import com.agh.parking.entity.ParkingFloor;
import com.agh.parking.entity.ParkingLot;
import com.agh.parking.entity.ParkingSpot;
import com.agh.parking.enums.SpotStatus;
import com.agh.parking.exception.ResourceNotFoundException;
import com.agh.parking.repository.ParkingFloorRepository;
import com.agh.parking.repository.ParkingLotRepository;
import com.agh.parking.repository.ParkingSpotRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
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


    public LotSpotResponseDto assignSpot(SpotRequestDto spotRequestDto){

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
        LotResponseDto lotDto = new LotResponseDto(
                parkingSpot.getFloor().getParkingLot().getId(),
                parkingSpot.getFloor().getParkingLot().getName(),
                parkingSpot.getFloor().getParkingLot().getAddress()
        );

        SpotResponseDto saved = new SpotResponseDto(
                savedSpot.getSpotNumber(),
                savedSpot.getFloor().getId(),
                savedSpot.getSpotType(),
                savedSpot.getStatus()
        );

        return new LotSpotResponseDto(lotDto, Arrays.asList(saved));

    }

    public LotSpotResponseDto findAllSpot(Long floorId, Long lotId){

        List<ParkingSpot> parkingSpots = parkingSpotRepository.findByFloorIdAndFloorParkingLotId(floorId,lotId);

        LotResponseDto lotDto = new LotResponseDto(
                parkingSpots.get(0).getFloor().getParkingLot().getId(),
                parkingSpots.get(0).getFloor().getParkingLot().getName(),
                parkingSpots.get(0).getFloor().getParkingLot().getAddress()
        );
        List<SpotResponseDto> response =  parkingSpots.stream()
                .map(parkingSpot -> new SpotResponseDto(
                        parkingSpot.getSpotNumber(),
                        parkingSpot.getFloor().getId(),
                        parkingSpot.getSpotType(),
                        parkingSpot.getStatus()
                        )
                ).toList();

        return new LotSpotResponseDto(lotDto, response);
    }
}
