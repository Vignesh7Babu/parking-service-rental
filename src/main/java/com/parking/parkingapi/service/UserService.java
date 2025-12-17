package com.parking.parkingapi.service;

import com.parking.parkingapi.dto.LoginRequest;
import com.parking.parkingapi.dto.UserResponse;
import com.parking.parkingapi.dto.UserSignupRequest;

public interface UserService {
		
	UserResponse registerUser(UserSignupRequest request);

    UserResponse login(LoginRequest request);

}
