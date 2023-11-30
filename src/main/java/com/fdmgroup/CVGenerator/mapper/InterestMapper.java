package com.fdmgroup.CVGenerator.mapper;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.InterestDTOcreate;
import com.fdmgroup.CVGenerator.model.Interest;

@Component
public class InterestMapper {
	
	public InterestMapper() {}
	
	
	public Interest toEntity(InterestDTOcreate dto) {
		
		Interest newInterest = new Interest();
		
		newInterest.setCertificateName(dto.getInterestName());
		newInterest.setCvTemplate(dto.getCvTemplate());
		
		return newInterest;
	}

}
