package com.parking.parkingapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.parking.parkingapi.dto.AddParkingSpaceRequest;
import com.parking.parkingapi.entity.ParkingSpace;
import com.parking.parkingapi.entity.User;
import com.parking.parkingapi.repository.ParkingSpaceRepository;
import com.parking.parkingapi.repository.UserRepository;

@Service
public class ParkingSpaceServiceImpl implements ParkingSpaceService {
	
    @Autowired
    private ParkingSpaceRepository parkingSpaceRepository;

    @Autowired
    private UserRepository userRepository;

	@Override
	public List<ParkingSpace> searchByPincode(String pincode) {
		return parkingSpaceRepository.findByPincode(pincode);
	}

	@Override
	public ParkingSpace addParkingSpace(AddParkingSpaceRequest request, String email) {
			User host = userRepository.findByEmail(email)
		        .orElseThrow(() -> new RuntimeException("Host not found"));

		    ParkingSpace space = new ParkingSpace();
		    space.setAreaName(request.getAreaName());
		    space.setAvailableFrom(request.getAvailableFrom());
		    space.setAvailableTo(request.getAvailableTo());
		    space.setPincode(request.getPincode());
		    space.setPricePerHour(request.getPricePerHour());
		    space.setHost(host);

		    return parkingSpaceRepository.save(space);
	}

}
