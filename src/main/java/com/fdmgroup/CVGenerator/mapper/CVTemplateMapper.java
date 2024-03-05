package com.fdmgroup.CVGenerator.mapper;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.CVTemplateDTOcreate;
import com.fdmgroup.CVGenerator.DTO.CVTemplateDTOget;
import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.Location;
import com.fdmgroup.CVGenerator.model.Stream;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.service.LocationService;
import com.fdmgroup.CVGenerator.service.StreamService;

import lombok.RequiredArgsConstructor;

/**
 * Mapper class for converting CVTemplateDTOcreate objects to CVTemplate entities.
 * Handles the conversion of data transfer objects (DTOs) to entities.
 *
 */
@Component
@RequiredArgsConstructor
public class CVTemplateMapper {
	private final LocationService locationService;
	private final StreamService streamService;
	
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
		Location location = locationService.getByLocationName(dto.getLocation());
		Stream stream = streamService.getByStreamName(dto.getStream());
		newCVTemplate.setLocation(location);
		newCVTemplate.setStream(stream);
		
		newCVTemplate.setExperiences(dto.getExperiences());
		newCVTemplate.setEducations(dto.getEducations());
		newCVTemplate.setCompetences(dto.getCompetences());
		newCVTemplate.setCertificates(dto.getCertificates());
		newCVTemplate.setLanguages(dto.getLanguages());
		newCVTemplate.setInterests(dto.getInterests());
				
		return newCVTemplate;
	}
	
	
	public CVTemplateDTOget toDto(CVTemplate cv) {
		CVTemplateDTOget dtoGet = new CVTemplateDTOget();
		
		dtoGet.setUser(cv.getUser().getEmail());
		dtoGet.setLocation(cv.getLocation().getLocationName());
		dtoGet.setStream(cv.getStream().getStreamName());
		dtoGet.setExperiences(cv.getExperiences());
		dtoGet.setEducations(cv.getEducations());
		dtoGet.setCompetences(cv.getCompetences());
		dtoGet.setCertificates(cv.getCertificates());
		dtoGet.setLanguages(cv.getLanguages());
		dtoGet.setInterests(cv.getInterests());
		
		return dtoGet;
	}

}
