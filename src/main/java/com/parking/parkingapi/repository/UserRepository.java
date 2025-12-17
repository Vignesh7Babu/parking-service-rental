package com.parking.parkingapi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.parking.parkingapi.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

	
	Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

}
