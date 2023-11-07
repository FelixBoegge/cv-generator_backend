package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Hobby;

public interface HobbyRepository extends JpaRepository<Hobby, Integer>{

	Optional<Hobby> findHobbyByHobbyName (String hobbyName);
	
}
