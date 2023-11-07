package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.Competence;
import com.fdmgroup.CVGenerator.repository.CompetenceRepository;

@Service
public class CompetenceService {

	private final CompetenceRepository competenceRepo;
    public CompetenceService(CompetenceRepository competenceRepo) {
        super();
        this.competenceRepo = competenceRepo;
    }
    
    public List<Competence> getAllCompetence() {
        return competenceRepo.findAll();
    }   
    
    public Competence getCompetenceById(int id) {
        Optional<Competence> competenceOptional = competenceRepo.findById(id);
        if (competenceOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Competence with id: " + id + " not found.");
        }
        return competenceOptional.get();
    }
    
    public Competence addCompetence(Competence competence) {
        return competenceRepo.save(competence);
    }
    
    public Competence updateCompetenceById (Competence competence, int id) {
        Optional<Competence> competenceOptional = competenceRepo.findById(id);
        if (competenceOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Competence with id: " + id + " not found.");
        }
        competence.setId(id);
        return competenceRepo.save(competence);
    }
    
	public void deleteCompetenceById(int id) {
		Optional<Competence> competenceOptional = competenceRepo.findById(id);
		if (competenceOptional.isEmpty()) {
			throw new ResourceNotFoundException("Competence with id: " + id + " not found.");
		}
		competenceRepo.deleteById(id);
	}
	
	public Competence findCompetenceByCompetenceName (String competenceName) {
        Optional<Competence> competenceOptional = competenceRepo.findCompetenceByCompetenceName(competenceName);
        if(competenceOptional.isEmpty()) {
        	throw new ResourceNotFoundException("Competence not found with name: " + competenceName);
        }
        return competenceOptional.get();
    }
	
}
