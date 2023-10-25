package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.TechnicalCV;
import com.fdmgroup.CVGenerator.repository.TechnicalCVRepository;

@Service
public class TechnicalCVService {

	@Autowired
	private TechnicalCVRepository repo;

	public TechnicalCVService(TechnicalCVRepository repo) {
		this.repo = repo;
	}

	public List<TechnicalCV> getAllTechnicalCV() {
		List<TechnicalCV> allTechnicalCVs = repo.findAll();
		return allTechnicalCVs;
	}

	public TechnicalCV getTechnicalCVById(int id) {
		Optional<TechnicalCV> optTechnicalCV = repo.findById(id);
		if (optTechnicalCV.isEmpty()) {
			throw new ResourceNotFoundException("TechnicalCV with id '" + id + "' not found");
		}
		return optTechnicalCV.get();
	}

	public TechnicalCV getTechnicalCVByFirstNameAndLastName(String firstName, String lastName) {
		Optional<TechnicalCV> optTechnicalCV = repo.findByFirstNameAndLastName(firstName, lastName);
		if (optTechnicalCV.isEmpty()) {
			throw new ResourceNotFoundException("TechnicalCV with first name '" + firstName + "' and last name '" + lastName + "' not found");
		}
		return optTechnicalCV.get();
	}

	public TechnicalCV addTechnicalCV(TechnicalCV technicalCv) {
		return repo.save(technicalCv);
	}

	public TechnicalCV updateTechnicalCV(TechnicalCV technicalCv, int id) {
		Optional<TechnicalCV> optTechnicalCV = repo.findById(id);
		if (optTechnicalCV.isEmpty()) {
			throw new ResourceNotFoundException("TechnicalCV with id '" + id + "' not found");
		}
		technicalCv.setId(id);
		return repo.save(technicalCv);
	}

	public void deleteTechnicalCV(int id) {
		Optional<TechnicalCV> optTechnicalCV = repo.findById(id);
		if (optTechnicalCV.isEmpty()) {
			throw new ResourceNotFoundException("TechnicalCV with id '" + id + "' not found");
		}
		repo.deleteById(id);
	}

}
