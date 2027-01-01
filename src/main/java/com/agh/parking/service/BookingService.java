package com.agh.parking.service;

import com.agh.parking.dto.booking.BookingSpotRequestDto;
import com.agh.parking.entity.ParkingLot;
import com.agh.parking.entity.ParkingSpot;
import com.agh.parking.entity.ParkingTicket;
import com.agh.parking.enums.SpotStatus;
import com.agh.parking.enums.VehicleType;
import com.agh.parking.exception.ResourceNotFoundException;
import com.agh.parking.repository.BookingRepository;
import com.agh.parking.repository.ParkingLotRepository;
import com.agh.parking.repository.ParkingSpotRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;


@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ParkingLotRepository parkingLotRepository;
    private final ParkingSpotRepository parkingSpotRepository;

    public BookingService(BookingRepository bookingRepository, ParkingLotRepository parkingLotRepository, ParkingSpotRepository parkingSpotRepository) {
        this.bookingRepository = bookingRepository;
        this.parkingLotRepository = parkingLotRepository;

        this.parkingSpotRepository = parkingSpotRepository;
    }

    public void bookASpotForVehicle(BookingSpotRequestDto bookingSpotRequestDto, Long lotId){

        ParkingLot parkingLot = parkingLotRepository.findById(lotId).orElseThrow(() -> new ResourceNotFoundException(" Invalid Lot " + lotId));
        ParkingSpot parkingSpot = parkingSpotRepository.findById(bookingSpotRequestDto.parkingSpotId()).orElseThrow(()->new ResourceNotFoundException("Invalid spot"));

        boolean floorExistByIb = parkingLot.getFloors().stream().anyMatch(parkingFloor -> parkingFloor.getId() == bookingSpotRequestDto.floorId());
        ParkingTicket parkingTicket = new ParkingTicket();

        if (floorExistByIb){
            parkingTicket.setParkingSpotId(parkingSpot);
            parkingTicket.setStatus(SpotStatus.OCCUPIED);
            parkingSpot.setSpotType(VehicleType.CAR);
            parkingSpot.setStatus(SpotStatus.RESERVED);
            parkingTicket.setVehicleRegistrationNumber(bookingSpotRequestDto.vehicleRegistrationNumber());
            bookingRepository.save(parkingTicket);
        }

    }

}
