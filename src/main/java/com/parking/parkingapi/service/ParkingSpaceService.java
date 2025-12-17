package com.parking.parkingapi.service;

import java.util.List;

import com.parking.parkingapi.dto.AddParkingSpaceRequest;
import com.parking.parkingapi.entity.ParkingSpace;

import com.parking.parkingapi.dto.AddParkingSpaceRequest;

public interface ParkingSpaceService {

    ParkingSpace addParkingSpace(AddParkingSpaceRequest request, String email);
    
    List<ParkingSpace> searchByPincode(String pincode);

}

