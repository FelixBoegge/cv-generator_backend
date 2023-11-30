package com.fdmgroup.CVGenerator.mapper;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.CompetenceDTOcreate;
import com.fdmgroup.CVGenerator.model.Competence;

@Component
public class CompetenceMapper {
	
	public CompetenceMapper() {}
	
	
	public Competence toEntity(CompetenceDTOcreate dto) {
		
		Competence newCompetence = new Competence();
		
		newCompetence.setCompetenceName(dto.getCompetenceName());
		newCompetence.setCvTemplate(dto.getCvTemplate());
		
		return newCompetence;
	}

}
