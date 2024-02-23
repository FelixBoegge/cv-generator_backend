package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.repository.LocationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LocationService {

	private final LocationRepository locationRepository;

	public List<Location> getAllLocations() {
		return locationRepository.findAll();
	}

	public Location addLocation(Location location) {
		return locationRepository.save(location);
	}

	public Location findByLocation(String location) {
		Optional<Location> optLocation = locationRepository.findByLocation(location);
		return optLocation.orElseThrow(()->new ResourceNotFoundException("Location '" + location + "' not found"));
	}
	
	
	
}
