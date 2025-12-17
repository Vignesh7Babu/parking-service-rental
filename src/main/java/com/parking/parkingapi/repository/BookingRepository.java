package com.parking.parkingapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parking.parkingapi.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
	
	
}
