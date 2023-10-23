package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.model.SkillSet;
import com.fdmgroup.CVGenerator.repository.SkillSetRepository;

@Service
public class SkillSetService {
	
	@Autowired private SkillSetRepository repo;

	public SkillSetService(SkillSetRepository repo) {
		this.repo = repo;
	}
	
	
	public List<SkillSet> getAllSkillSets() {
		List<SkillSet> skillSets = repo.findAll();
		return skillSets;
	}
	
	
	public SkillSet getSkillSetById(int id) {
		Optional<SkillSet> optSkillSet = repo.findById(id);
		if (optSkillSet.isEmpty()) {
			// throws ResourceNotFoundException
		}
		return optSkillSet.get();
	}
	
	
	public SkillSet getSkillSetByCategory(String category) {
		Optional<SkillSet> optSkillSet = repo.findBySkillCategory(category);
		if (optSkillSet.isEmpty()) {
			// throws ResourceNotFoundException
		}
		return optSkillSet.get();
	}
	
	
	public SkillSet addSkillSet(SkillSet skillSet) {
		Optional<SkillSet> optSkillSet = repo.findBySkillCategory(skillSet.getSkillCategory());
		if (optSkillSet.isPresent()) {
			// throw ResourceAlreadyExistsExpection
		}
		return repo.save(skillSet);
	}
	
	
	public SkillSet updateSkillSet(SkillSet skillSet, int id) {
		Optional<SkillSet> optSkillSet = repo.findBySkillCategory(skillSet.getSkillCategory());
		if (optSkillSet.isPresent()) {
			// throw ResourceAlreadyExistsExpection
		}
		Optional<SkillSet> optSkillSetById = repo.findById(id);
		if (optSkillSetById.isEmpty()) {
			// throw ResourceNotFoundException
		}
		skillSet.setId(id);
		return repo.save(skillSet);
	}
	
	
	public void deleteSkillSetById(int id) {
		Optional<SkillSet> optSkillSet = repo.findById(id);
		if (optSkillSet.isEmpty()) {
			// throw ResourceNotFoundException
		}
		repo.deleteById(id);
	}
	
	

}
