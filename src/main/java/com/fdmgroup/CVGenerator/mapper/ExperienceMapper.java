package com.fdmgroup.CVGenerator.mapper;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.ExperienceDTOcreate;
import com.fdmgroup.CVGenerator.model.Experience;

@Component
public class ExperienceMapper {
	
	public ExperienceMapper() {}
	
	
	public Experience toEntity(ExperienceDTOcreate dto) {
		
		Experience newExperience = new Experience();
		
		newExperience.setJobTitle(dto.getJobTitle());
		newExperience.setCompanyName(dto.getCompanyName());
		newExperience.setCompanyPlace(dto.getCompanyPlace());
		newExperience.setStartDate(dto.getStartDate());
		newExperience.setEndDate(dto.getEndDate());
		newExperience.setCvTemplate(dto.getCvTemplate());
		newExperience.setPositionsFeatures(dto.getPositionFeatures());
		
		return newExperience;
	}

}
