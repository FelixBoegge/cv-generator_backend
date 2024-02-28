package com.fdmgroup.CVGenerator.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.model.LocationDependentProperties;
import com.fdmgroup.CVGenerator.repository.LocationDependentPropertiesRepository;

import lombok.RequiredArgsConstructor;

/**
 * Service class for managing minimum and maximum values for various input fields (in sets).
 * Handles operations like retrieving and updating the minimum and maximum values.
 *
 */
@RequiredArgsConstructor
@Service
public class LocationDependentPropertiesService {
	
	private final LocationDependentPropertiesRepository minMaxNumberInputRepo;


	// get all
	public List<LocationDependentProperties> getAllMinMaxNumberInput() {
		return minMaxNumberInputRepo.findAll();
	};
	
	// temp
	public LocationDependentProperties get1MinMaxNumberInput() {
		return minMaxNumberInputRepo.findAll().get(0);
	};
	
//	// get  by location
//	public  MinMaxNumberInput getMinMaxNumberInputByLocation(String location) {
//		Optional<MinMaxNumberInput> optMinMaxNumberInputGet = minMaxNumberInputRepo.findByLocation(location);
//		if (optMinMaxNumberInputGet.isEmpty()) {
//			throw new ResourceNotFoundException("Set of minMaxNumberInput with location key '" + location + "' not found");
//		}
//		return optMinMaxNumberInputGet.get();
//	};
	
	// add 
	public void addMinMaxNumberInput(LocationDependentProperties newSet) {
        minMaxNumberInputRepo.save(newSet);
    }

	public LocationDependentProperties getMinMaxNumberInputByLocation(Location location) {
		return minMaxNumberInputRepo.findByLocation(location);
	};
	
//	// update by location
//	public void updateMinMaxNumberInputByLocation(MinMaxNumberInput newSet, String location) {
//		Optional<MinMaxNumberInput> optMinMaxNumberInputUpdate = minMaxNumberInputRepo.findByLocation(location);
//		if (optMinMaxNumberInputUpdate.isEmpty()) {
//			throw new ResourceNotFoundException("Set of minMaxNumberInput with location key '" + location + "' not found");
//		}
//		newSet.setId(optMinMaxNumberInputUpdate.get().getId());
//		minMaxNumberInputRepo.save(newSet);
//	};
//	
//	// delete by location
//	public void deleteMinMaxNumberInputByLocation(MinMaxNumberInput setToDelete, String location) {
//		Optional<MinMaxNumberInput> optMinMaxNumberInputDelete = minMaxNumberInputRepo.findByLocation(location);
//		if (optMinMaxNumberInputDelete.isEmpty()) {
//			throw new ResourceNotFoundException("Set of minMaxNumberInput with location key '" + location + "' not found");
//		}
//		minMaxNumberInputRepo.deleteByLocation(location);
//	};

}
