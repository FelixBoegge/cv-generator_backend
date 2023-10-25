package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.BusinessCV;
import com.fdmgroup.CVGenerator.repository.BusinessCVRepository;

@Service
public class BusinessCVService {

	@Autowired
	private BusinessCVRepository repo;

	public BusinessCVService(BusinessCVRepository repo) {
		this.repo = repo;
	}

	public List<BusinessCV> getAllBusinessCV() {
		List<BusinessCV> allBusinessCVs = repo.findAll();
		return allBusinessCVs;
	}

	public BusinessCV getBusinessCVById(int id) {
		Optional<BusinessCV> optBusinessCV = repo.findById(id);
		if (optBusinessCV.isEmpty()) {
			throw new ResourceNotFoundException("BusinessCV with id '" + id + "' not found");
		}
		return optBusinessCV.get();
	}

	public BusinessCV getBusinessCVByFirstNameAndLastName(String firstName, String lastName) {
		Optional<BusinessCV> optBusinessCV = repo.findByFirstNameAndLastName(firstName, lastName);
		if (optBusinessCV.isEmpty()) {
			throw new ResourceNotFoundException("BusinessCV with first name '" + firstName + "' and last name '" + lastName + "' not found");
		}
		return optBusinessCV.get();
	}

	public BusinessCV addBusinessCV(BusinessCV businessCv) {
		return repo.save(businessCv);
	}

	public BusinessCV updateBusinessCV(BusinessCV businessCv, int id) {
		Optional<BusinessCV> optBusinessCV = repo.findById(id);
		if (optBusinessCV.isEmpty()) {
			throw new ResourceNotFoundException("BusinessCV with id '" + id + "' not found");
		}
		businessCv.setId(id);
		return repo.save(businessCv);
	}

	public void deleteBusinessCV(int id) {
		Optional<BusinessCV> optBusinessCV = repo.findById(id);
		if (optBusinessCV.isEmpty()) {
			throw new ResourceNotFoundException("BusinessCV with id '" + id + "' not found");
		}
		repo.deleteById(id);
	}

}
