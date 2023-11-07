package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Interest;

public interface InterestRepository extends JpaRepository<Interest, Integer>{
	
	Optional<Interest> findInterestByInterestName (String interestName);

}
