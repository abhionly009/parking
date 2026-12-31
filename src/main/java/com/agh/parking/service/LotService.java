package com.agh.parking.service;

import com.agh.parking.dto.LotRequestDto;
import com.agh.parking.dto.LotResponseDto;
import com.agh.parking.entity.ParkingLot;
import com.agh.parking.exception.ResourceNotFoundException;
import com.agh.parking.repository.ParkingLotRepository;
import org.springframework.stereotype.Service;


@Service
public class LotService {

    private final ParkingLotRepository parkingLotRepository;

    public LotService(ParkingLotRepository parkingLotRepository) {
        this.parkingLotRepository = parkingLotRepository;
    }

    public LotResponseDto saveLot(LotRequestDto requestDto){
        ParkingLot parkingLot = new ParkingLot();
        parkingLot.setAddress(requestDto.address());
        parkingLot.setName(requestDto.name());
        ParkingLot savedLot =  parkingLotRepository.save(parkingLot);
        return new LotResponseDto(savedLot.getId(),savedLot.getName(), savedLot.getAddress());
    }

    public LotResponseDto getParkingLot(Long id){
       ParkingLot lotFound =  parkingLotRepository.findById(id).orElseThrow(()->
               new ResourceNotFoundException("parking lot not found with given " + id));
       return new LotResponseDto(lotFound.getId(), lotFound.getName(), lotFound.getAddress());
    }
}
