package com.parking.parkingapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parking.parkingapi.entity.ParkingSpace;

public interface ParkingSpaceRepository extends JpaRepository<ParkingSpace, Long> {
	
	List<ParkingSpace> findByPincode(String pincode);

}
