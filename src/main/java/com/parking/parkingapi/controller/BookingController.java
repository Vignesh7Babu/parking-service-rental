package com.parking.parkingapi.controller;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.parking.parkingapi.dto.BookingRequest;
import com.parking.parkingapi.entity.Booking;
import com.parking.parkingapi.repository.BookingRepository;

@RestController
@RequestMapping("/api/booking")
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @PostMapping("/reserve")
    public ResponseEntity<?> reserve(@RequestBody BookingRequest request) {

        Booking booking = new Booking();
        booking.setParkingSpaceId(request.getParkingSpaceId());
        booking.setConsumerId(1L); // later from JWT
        booking.setBookingDate(LocalDate.now());
        booking.setFromTime(LocalTime.parse(request.getFromTime()));
        booking.setToTime(LocalTime.parse(request.getToTime()));
        booking.setStatus("BOOKED");

        return ResponseEntity.ok(bookingRepository.save(booking));
    }
}
