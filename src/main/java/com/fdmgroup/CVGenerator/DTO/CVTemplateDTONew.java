package com.fdmgroup.CVGenerator.DTO;

import java.util.List;

import com.fdmgroup.CVGenerator.model.Certificate;
import com.fdmgroup.CVGenerator.model.Competence;
import com.fdmgroup.CVGenerator.model.Education;
import com.fdmgroup.CVGenerator.model.Experience;
import com.fdmgroup.CVGenerator.model.Interest;
import com.fdmgroup.CVGenerator.model.Language;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.model.User;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CVTemplateDTONew {

	private User user;
	private String firstName;
	private String lastName;
	private String location;
	private String stream;
	private ProfilePicture profilePicture;
	private List<Experience> experience;
	private List<Education> education;
	private List<Competence> competence;
	private List<Certificate> certificate;
	private List<Language> language;
	private List<Interest> interest;
	
	public CVTemplateDTONew() {}

}
