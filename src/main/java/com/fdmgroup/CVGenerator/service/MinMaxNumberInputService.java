package com.fdmgroup.CVGenerator.service;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.model.MinMaxNumberInput;
import com.fdmgroup.CVGenerator.repository.MinMaxNumberInputRepository;

/**
 * Service class for managing minimum and maximum values for various input fields (in sets).
 * Handles operations like retrieving and updating the minimum and maximum values.
 *
 */
@Service
public class MinMaxNumberInputService {
	
	private final MinMaxNumberInputRepository minMaxNumberInputRepo;

	public MinMaxNumberInputService(MinMaxNumberInputRepository minMaxNumberInputRepo) {
		this.minMaxNumberInputRepo = minMaxNumberInputRepo;
	}
	
	public MinMaxNumberInput getMinMaxNumberInput() {
		return minMaxNumberInputRepo.findAll().get(0);
	};
	
	public MinMaxNumberInput updateMinMaxNumberInput(MinMaxNumberInput newSet) {
		newSet.setId(1);
		return minMaxNumberInputRepo.save(newSet);
	};
	
	public MinMaxNumberInput addMinMaxNumberInput(MinMaxNumberInput newSet) {
        return minMaxNumberInputRepo.save(newSet);
    };

}
