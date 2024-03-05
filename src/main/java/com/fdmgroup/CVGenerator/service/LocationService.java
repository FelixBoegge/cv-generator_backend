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

	private final LocationRepository locationRepo;

	
	// get all locations
	public List<Location> getAllLocations() {
		return locationRepo.findAll();
	}
	
	// get by locationName
	public Location getByLocationName(String locationName) {
		Optional<Location> optLocation = locationRepo.findByLocationName(locationName);
		return optLocation.orElseThrow(()->new ResourceNotFoundException("Location '" + locationName + "' not found"));
	}
	
	// add new location
	public void addLocation(Location location) {
		locationRepo.save(location);
	}
	
	// update by locationName
	public void updateByLocationName(String locationName, Location newLocation) {
		Optional<Location> optLocationUpdate = locationRepo.findByLocationName(locationName);
		if (optLocationUpdate.isEmpty()) {
			throw new ResourceNotFoundException("Location '" + locationName + "' not found");
		}
		newLocation.setId(optLocationUpdate.get().getId());
		locationRepo.save(newLocation);
	}
	
	// delete by locationName
	public void deleteByLocationName(String locationName) {
		Optional<Location> optLocationDelete = locationRepo.findByLocationName(locationName);
		if (optLocationDelete.isEmpty()) {
			throw new ResourceNotFoundException("Location '" + locationName + "' not found");
		}
		locationRepo.deleteByLocationName(locationName);
	}
	
}
