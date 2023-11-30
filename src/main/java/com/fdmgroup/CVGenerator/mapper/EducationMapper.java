package com.fdmgroup.CVGenerator.mapper;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.EducationDTOcreate;
import com.fdmgroup.CVGenerator.model.Education;

@Component
public class EducationMapper {
	
	public EducationMapper() {}
	
	
	public Education toEntity(EducationDTOcreate dto) {
		
		Education newEducation = new Education();
		
		newEducation.setDegree(dto.getDegree());
		newEducation.setStudyTitle(dto.getStudyTitle());
		newEducation.setUniversityName(dto.getUniversityName());
		newEducation.setUniversityPlace(dto.getUniversityPlace());
		newEducation.setThesisTitle(dto.getThesisTitle());
		newEducation.setStartDate(dto.getStartDate());
		newEducation.setEndDate(dto.getEndDate());
		newEducation.setCvTemplate(dto.getCvTemplate());
		newEducation.setKeyModules(dto.getKeyModules());
		
		return newEducation;
	}

}
