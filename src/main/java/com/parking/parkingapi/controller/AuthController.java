package com.parking.parkingapi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.parking.parkingapi.dto.LoginRequest;
import com.parking.parkingapi.dto.UserResponse;
import com.parking.parkingapi.dto.UserSignupRequest;
import com.parking.parkingapi.entity.User;
import com.parking.parkingapi.repository.UserRepository;
import com.parking.parkingapi.security.JwtUtil;
import com.parking.parkingapi.service.UserService;
import org.springframework.web.bind.annotation.RequestMethod;

@CrossOrigin(origins = "http://localhost:3000",allowedHeaders = "*",methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE})
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	 @Autowired
	    private UserService userService;
	 
//	 @Autowired
//	 private AuthenticationManager authenticationManager;
	 
	 @Autowired
	 private UserRepository userRepository;

	 @Autowired
	 private JwtUtil jwtUtil;
	 
	 @Autowired
	 private PasswordEncoder passwordEncoder;

	    @PostMapping("/signup")
	    public ResponseEntity<UserResponse> signup(@RequestBody UserSignupRequest request) {
	        return ResponseEntity.ok(userService.registerUser(request));
	    }

//	    @PostMapping("/login")
//	    public ResponseEntity<UserResponse> login(@RequestBody LoginRequest request) {

//	        Authentication authentication = authenticationManager.authenticate(
//	            new UsernamePasswordAuthenticationToken(
//	                request.getEmail(),
//	                request.getPassword()
//	            )
//	        );
	    	@PostMapping("/login")
	    	public ResponseEntity<UserResponse> login(@RequestBody LoginRequest request) {

	    	    User user = userRepository.findByEmail(request.getEmail())
	    	            .orElseThrow(() -> new RuntimeException("User not found"));

	    	    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
	    	        throw new RuntimeException("Invalid password");
	    	    }

	    	    String token = jwtUtil.generateToken(
	    	            user.getEmail(),
	    	            user.getRole().getRoleName()
	    	    );

	    	    UserResponse response = new UserResponse();
	    	    response.setEmail(user.getEmail());
	    	    response.setRole(user.getRole().getRoleName());
	    	    response.setToken(token);

	    	    return ResponseEntity.ok(response);
	    	}

//	        User user = userRepository.findByEmail(request.getEmail())
//	                .orElseThrow(() -> new RuntimeException("User not found"));
//
//	        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().getRoleName());
//
//	        UserResponse response = new UserResponse();
//	        response.setToken(token);
//	        response.setRole(user.getRole().getRoleName());
//	        response.setEmail(user.getEmail());
//
//	        return ResponseEntity.ok(response);
//	    }

}
