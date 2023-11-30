package com.fdmgroup.CVGenerator.mapper;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.LanguageDTOcreate;
import com.fdmgroup.CVGenerator.model.Language;

@Component
public class LanguageMapper {

	public LanguageMapper() {}
	
	
	public Language toEntity(LanguageDTOcreate dto) {
		
		Language newLanguage = new Language();
		
		newLanguage.setLanguageType(dto.getLanguageType());
		newLanguage.setLanguageLevel(dto.getLanguageLevel());
		newLanguage.setCvTemplate(dto.getCvTemplate());
		
		return newLanguage;
	}

}
