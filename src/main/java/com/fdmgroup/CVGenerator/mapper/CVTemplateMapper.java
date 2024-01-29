package com.fdmgroup.CVGenerator.mapper;

import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.CVTemplateDTOcreate;
import com.fdmgroup.CVGenerator.model.CVTemplate;

/**
 * Mapper class for converting CVTemplateDTOcreate objects to CVTemplate entities.
 * Handles the conversion of data transfer objects (DTOs) to entities.
 *
 */
@Component
public class CVTemplateMapper {
	
	private ExperienceMapper experienceMapper;
	private EducationMapper educationMapper;
	private CompetenceMapper competenceMapper;
	private CertificateMapper certificateMapper;
	private LanguageMapper languageMapper;
	private InterestMapper interestMapper;
	
	public CVTemplateMapper() {}
	
	
	
	/**
     * Converts a CVTemplateDTOcreate object to a CVTemplate entity.
     *
     * @param dto The CVTemplateDTOcreate object to convert.
     * @return The corresponding CVTemplate entity.
     */
	public CVTemplate toEntity(CVTemplateDTOcreate dto) {
		
		CVTemplate newCVTemplate = new CVTemplate();
		
		// Map individual fields from DTO to the corresponding fields in the entity
		newCVTemplate.setFirstName(dto.getFirstName());
		newCVTemplate.setLastName(dto.getLastName());
		newCVTemplate.setLocation(dto.getLocation());
		newCVTemplate.setStream(dto.getStream());
		newCVTemplate.setProfilePicture(dto.getProfilePicture());
		
		// Map collections from DTO to the corresponding collections in the entity
		newCVTemplate.setExperience(dto.getExperiences().stream().map(experienceMapper::toEntity).collect(Collectors.toList()));
		newCVTemplate.setEducation(dto.getEducations().stream().map(educationMapper::toEntity).collect(Collectors.toList()));
		newCVTemplate.setCompetence(dto.getCompetences().stream().map(competenceMapper::toEntity).collect(Collectors.toList()));
		newCVTemplate.setCertificate(dto.getCertificates().stream().map(certificateMapper::toEntity).collect(Collectors.toList()));
		newCVTemplate.setLanguage(dto.getLanguages().stream().map(languageMapper::toEntity).collect(Collectors.toList()));
		newCVTemplate.setInterest(dto.getInterests().stream().map(interestMapper::toEntity).collect(Collectors.toList()));
		
//		newCVTemplate.setExperience(dto.getExperiences());
//		newCVTemplate.setEducation(dto.getEducations());
//		newCVTemplate.setCompetence(dto.getCompetences());
//		newCVTemplate.setCertificate(dto.getCertificates());
//		newCVTemplate.setLanguage(dto.getLanguages());
//		newCVTemplate.setInterest(dto.getInterests());
		
		return newCVTemplate;
	}

}
