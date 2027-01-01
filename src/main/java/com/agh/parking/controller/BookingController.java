package com.agh.parking.controller;

import com.agh.parking.dto.booking.BookingSpotRequestDto;
import com.agh.parking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book")
public class BookingController {

    private final BookingService bookingService;


    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/ticket/{lotId}")
    public void bookASpot(@Valid @RequestBody BookingSpotRequestDto bookingSpotRequestDto, @PathVariable Long lotId){
        bookingService.bookASpotForVehicle(bookingSpotRequestDto,lotId);

    }

}
