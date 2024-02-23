package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.MinMaxNumberInput;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.repository.MinMaxNumberInputRepository;

import lombok.RequiredArgsConstructor;

/**
 * Service class for managing minimum and maximum values for various input fields (in sets).
 * Handles operations like retrieving and updating the minimum and maximum values.
 *
 */
@RequiredArgsConstructor
@Service
public class MinMaxNumberInputService {
	
	private final MinMaxNumberInputRepository minMaxNumberInputRepo;


	// get all
	public List<MinMaxNumberInput> getAllMinMaxNumberInput() {
		return minMaxNumberInputRepo.findAll();
	};
	
	// temp
	public MinMaxNumberInput get1MinMaxNumberInput() {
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
	public void addMinMaxNumberInput(MinMaxNumberInput newSet) {
        minMaxNumberInputRepo.save(newSet);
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
