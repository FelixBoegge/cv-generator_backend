package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceAlreadyExistsException;
import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.SkillSet;
import com.fdmgroup.CVGenerator.repository.SkillSetRepository;

@Service
public class SkillSetService {

	@Autowired
	private SkillSetRepository repo;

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
			throw new ResourceNotFoundException("Skill Set with id '" + id + "' not found");
		}
		return optSkillSet.get();
	}

	public SkillSet getSkillSetByName(String name) {
		Optional<SkillSet> optSkillSet = repo.findByName(name);
		if (optSkillSet.isEmpty()) {
			throw new ResourceNotFoundException("Skill Set with name '" + name + "' not found");
		}
		return optSkillSet.get();
	}

	public SkillSet addSkillSet(SkillSet skillSet) {
		Optional<SkillSet> optSkillSet = repo.findByName(skillSet.getName());
		if (optSkillSet.isPresent()) {
			throw new ResourceAlreadyExistsException("Skill Set with name '" + skillSet.getName() + "' already exists");
		}
		return repo.save(skillSet);
	}

	public SkillSet updateSkillSet(SkillSet skillSet, int id) {
		Optional<SkillSet> optSkillSet = repo.findByName(skillSet.getName());
		if (optSkillSet.isPresent()) {
			throw new ResourceAlreadyExistsException("Skill Set with name '" + skillSet.getName() + "' already exists");
		}
		Optional<SkillSet> optSkillSetById = repo.findById(id);
		if (optSkillSetById.isEmpty()) {
			throw new ResourceNotFoundException("Skill Set with id '" + id + "' not found");
		}
		skillSet.setId(id);
		return repo.save(skillSet);
	}

	public void deleteSkillSetById(int id) {
		Optional<SkillSet> optSkillSet = repo.findById(id);
		if (optSkillSet.isEmpty()) {
			throw new ResourceNotFoundException("Skill Set with id '" + id + "' not found");
		}
		repo.deleteById(id);
	}

}
