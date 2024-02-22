package com.fdmgroup.CVGenerator.mapper;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.CVTemplateDTOcreate;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.User;

import lombok.NoArgsConstructor;

/**
 * Mapper class for converting CVTemplateDTOcreate objects to CVTemplate entities.
 * Handles the conversion of data transfer objects (DTOs) to entities.
 *
 */
@Component
@NoArgsConstructor
public class CVTemplateMapper {
	/**
     * Converts a CVTemplateDTOcreate object to a CVTemplate entity.
     *
     * @param dto The CVTemplateDTOcreate object to convert.
     * @return The corresponding CVTemplate entity.
     */
	public CVTemplate toEntity(CVTemplateDTOcreate dto, User user) {
		
		CVTemplate newCVTemplate = new CVTemplate();
		
		newCVTemplate.setUser(user);
		user.getCvs().add(newCVTemplate);
		
		// Map individual fields from user to corresponding fields in the entity
		newCVTemplate.setLocation(dto.getLocation());
		newCVTemplate.setStream(dto.getStream());
		
		newCVTemplate.setExperiences(dto.getExperiences());
		newCVTemplate.setEducations(dto.getEducations());
		newCVTemplate.setCompetences(dto.getCompetences());
		newCVTemplate.setCertificates(dto.getCertificates());
		newCVTemplate.setLanguages(dto.getLanguages());
		newCVTemplate.setInterests(dto.getInterests());
				
		return newCVTemplate;
	}

}
