package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.FDMTraining;
import com.fdmgroup.CVGenerator.repository.FDMTrainingRepository;

@Service
public class FDMTrainingService {
	
	private final FDMTrainingRepository fdmTrainingRepo;
    public FDMTrainingService(FDMTrainingRepository fdmTrainingRepo) {
        super();
        this.fdmTrainingRepo = fdmTrainingRepo;
    }
    
    public List<FDMTraining> getAllFDMTraining() {
        return fdmTrainingRepo.findAll();
    }   
    
    public FDMTraining getFDMTrainingById(int id) {
        Optional<FDMTraining> fdmTrainingOptional = fdmTrainingRepo.findById(id);
        if (fdmTrainingOptional.isEmpty()) {
        	throw new ResourceNotFoundException("FDMTraining with id: " + id + " not found.");
        }
        return fdmTrainingOptional.get();
    }
    
    public FDMTraining addFDMTraining(FDMTraining fdmTraining) {
        return fdmTrainingRepo.save(fdmTraining);
    }
    
    public FDMTraining updateFDMTrainingById (FDMTraining fdmTraining, int id) {
        Optional<FDMTraining> experienceOptional = fdmTrainingRepo.findById(id);
        if (experienceOptional.isEmpty()) {
        	throw new ResourceNotFoundException("FDMTraining with id: " + id + " not found.");
        }
        fdmTraining.setId(id);
        return fdmTrainingRepo.save(fdmTraining);
    }
    
	public void deleteFDMTrainingById(int id) {
		Optional<FDMTraining> fdmTrainingOptional = fdmTrainingRepo.findById(id);
		if (fdmTrainingOptional.isEmpty()) {
			throw new ResourceNotFoundException("FDMTraining with id: " + id + " not found.");
		}
		fdmTrainingRepo.deleteById(id);
	}
	
}
