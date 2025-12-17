package com.parking.parkingapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.parking.parkingapi.dto.LoginRequest;
import com.parking.parkingapi.dto.UserResponse;
import com.parking.parkingapi.dto.UserSignupRequest;
import com.parking.parkingapi.entity.Role;
import com.parking.parkingapi.entity.User;
import com.parking.parkingapi.repository.RoleRepository;
import com.parking.parkingapi.repository.UserRepository;
import com.parking.parkingapi.security.JwtUtil;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private RoleRepository roleRepository;

	
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtUtil jwtUtil;

	
	private UserResponse mapToResponse(User user) {
	    UserResponse response = new UserResponse();
	    response.setId(user.getId());
	    response.setFirstName(user.getFirstName());
	    response.setLastName(user.getLastName());
	    response.setEmail(user.getEmail());
	    if (user.getRole() != null) {
	        response.setRole(user.getRole().getRoleName());
	    }
	    return response;
	}

	@Override
	public UserResponse registerUser(UserSignupRequest request) {

	    if (userRepository.existsByEmail(request.getEmail())) {
	        throw new RuntimeException("Email already registered");
	    }

	    Role role = roleRepository
	            .findById(request.getRoleId())
	            .orElseThrow(() -> new RuntimeException("Role not found"));

	    User user = new User();
	    user.setFirstName(request.getFirstName());
	    user.setLastName(request.getLastName());
	    user.setEmail(request.getEmail());
	    user.setMobileNumber(request.getMobileNumber());
	    user.setPassword(passwordEncoder.encode(request.getPassword()));
	    user.setAuthProvider("LOCAL");
	    user.setPincode(request.getPincode());
	    user.setRole(role); // 🔥 FIXED

	    User savedUser = userRepository.save(user);
	    return mapToResponse(savedUser);
	}

	
	@Override
	public UserResponse login(LoginRequest request) {
		  User user = userRepository.findByEmail(request.getEmail())
		            .orElseThrow(() -> new RuntimeException("Invalid email or password"));

		    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
		        throw new RuntimeException("Invalid password");
		    }

		    UserResponse response = mapToResponse(user);
		    response.setToken(jwtUtil.generateToken(user.getEmail(),user.getRole().getRoleName()));
		    return response;

	}
	

}
