package com.fdmgroup.CVGenerator.DTO;

import java.util.List;

import com.fdmgroup.CVGenerator.model.Certificate;
import com.fdmgroup.CVGenerator.model.Competence;
import com.fdmgroup.CVGenerator.model.Education;
import com.fdmgroup.CVGenerator.model.Experience;
import com.fdmgroup.CVGenerator.model.Interest;
import com.fdmgroup.CVGenerator.model.Language;
import com.fdmgroup.CVGenerator.model.enums.Location;
import com.fdmgroup.CVGenerator.model.enums.Stream;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class CVTemplateDTOcreate {

	@Enumerated(EnumType.STRING)
	private Location location;
	
	@Enumerated(EnumType.STRING)
	private Stream stream;
	
	private List<Experience> experiences;
	private List<Education> educations;
	private List<Competence> competences;
	private List<Certificate> certificates;
	private List<Language> languages;
	private List<Interest> interests;
	
}
