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
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Objects;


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


    @Transactional
    public synchronized void bookASpotForVehicle(
            BookingSpotRequestDto dto,
            Long lotId) {

        ParkingLot parkingLot = parkingLotRepository.findById(lotId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invalid Lot " + lotId));

        ParkingSpot parkingSpot = parkingSpotRepository.findById(dto.parkingSpotId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Invalid spot"));

        boolean floorExists = parkingLot.getFloors().stream()
                .anyMatch(floor ->
                        Objects.equals(floor.getId(), dto.floorId()));

        if (!floorExists) {
            throw new ResourceNotFoundException("Invalid floor for this lot");
        }

        // Check whether the spot is already booked
        if (parkingSpot.getStatus() != SpotStatus.AVAIlABLE) {
            throw new ResourceNotFoundException("Parking spot is not available");
        }

        parkingSpot.setSpotType(VehicleType.CAR);
        parkingSpot.setStatus(SpotStatus.RESERVED);

        ParkingTicket ticket = new ParkingTicket();
        ticket.setParkingSpotId(parkingSpot);
        ticket.setStatus(SpotStatus.OCCUPIED);
        ticket.setVehicleRegistrationNumber(dto.vehicleRegistrationNumber());

        parkingSpotRepository.save(parkingSpot);
        bookingRepository.save(ticket);
    }

}
