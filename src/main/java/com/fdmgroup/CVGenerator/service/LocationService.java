package com.fdmgroup.CVGenerator.service;

import java.util.List;

import org.springframework.stereotype.Service;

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
	
	
	
}
