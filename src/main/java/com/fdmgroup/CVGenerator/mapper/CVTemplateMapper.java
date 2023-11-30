package com.fdmgroup.CVGenerator.mapper;

import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.CVTemplateDTOcreate;
import com.fdmgroup.CVGenerator.model.CVTemplate;

@Component
public class CVTemplateMapper {
	
	private ExperienceMapper experienceMapper;
	private EducationMapper educationMapper;
	private CompetenceMapper competenceMapper;
	private CertificateMapper certificateMapper;
	private LanguageMapper languageMapper;
	private InterestMapper interestMapper;
	
	public CVTemplateMapper() {}
	
	
	public CVTemplate toEntity(CVTemplateDTOcreate dto) {
		
		CVTemplate newCVTemplate = new CVTemplate();
		
		newCVTemplate.setFirstName(dto.getFirstName());
		newCVTemplate.setLastName(dto.getLastName());
		newCVTemplate.setLocation(dto.getLocation());
		newCVTemplate.setStream(dto.getStream());
		newCVTemplate.setProfilePicture(dto.getProfilePicture());
				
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
