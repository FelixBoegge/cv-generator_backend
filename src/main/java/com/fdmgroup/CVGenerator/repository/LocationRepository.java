package com.fdmgroup.CVGenerator.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fdmgroup.CVGenerator.model.Location;

public interface LocationRepository extends JpaRepository<Location, Integer> {

	Optional<Location> findByLocationName(String locationName);
	
	void deleteByLocationName(String locationName);
}
