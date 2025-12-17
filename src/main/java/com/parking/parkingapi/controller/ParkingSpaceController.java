package com.parking.parkingapi.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.parking.parkingapi.dto.AddParkingSpaceRequest;
import com.parking.parkingapi.entity.ParkingSpace;
import com.parking.parkingapi.service.ParkingSpaceService;

@RestController
@RequestMapping("/api/parking")
@CrossOrigin(origins = "http://localhost:3000")
public class ParkingSpaceController {
	
	   @Autowired
	    private ParkingSpaceService parkingSpaceService;

	    @PostMapping("/add")
	    public ResponseEntity<ParkingSpace> addParkingSpace(
	            @RequestBody AddParkingSpaceRequest request) {
	    	
	    	Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	    	String email = auth.getName();   // from JWT
	        ParkingSpace savedSpace = parkingSpaceService.addParkingSpace(request, email);
	        return ResponseEntity.ok(savedSpace);

	    }
	    
	    @GetMapping(value = "/search", produces = "application/json")
	    public ResponseEntity<List<ParkingSpace>> search(@RequestParam String pincode) {
	        return ResponseEntity.ok(parkingSpaceService.searchByPincode(pincode));
	    }
}