package com.fdmgroup.CVGenerator.DTO;

import java.util.List;

import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.model.enums.Location;
import com.fdmgroup.CVGenerator.model.enums.Stream;

public class CVTemplateDTOcreate {

	private String firstName;
	private String lastName;
	private Location location;
	private Stream stream;
	private ProfilePicture profilePicture;
	private List<ExperienceDTOcreate> experiences;
	private List<EducationDTOcreate> educations;
	private List<CompetenceDTOcreate> competences;
	private List<CertificateDTOcreate> certificates;
	private List<LanguageDTOcreate> languages;
	private List<InterestDTOcreate> interests;
	
	public CVTemplateDTOcreate() {}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	public Stream getStream() {
		return stream;
	}

	public void setStream(Stream stream) {
		this.stream = stream;
	}

	public ProfilePicture getProfilePicture() {
		return profilePicture;
	}

	public void setProfilePicture(ProfilePicture profilePicture) {
		this.profilePicture = profilePicture;
	}

	public List<ExperienceDTOcreate> getExperiences() {
		return experiences;
	}

	public void setExperiences(List<ExperienceDTOcreate> experiences) {
		this.experiences = experiences;
	}

	public List<EducationDTOcreate> getEducations() {
		return educations;
	}

	public void setEducations(List<EducationDTOcreate> educations) {
		this.educations = educations;
	}

	public List<CompetenceDTOcreate> getCompetences() {
		return competences;
	}

	public void setCompetences(List<CompetenceDTOcreate> competences) {
		this.competences = competences;
	}

	public List<CertificateDTOcreate> getCertificates() {
		return certificates;
	}

	public void setCertificates(List<CertificateDTOcreate> certificates) {
		this.certificates = certificates;
	}

	public List<LanguageDTOcreate> getLanguages() {
		return languages;
	}

	public void setLanguages(List<LanguageDTOcreate> languages) {
		this.languages = languages;
	}

	public List<InterestDTOcreate> getInterests() {
		return interests;
	}

	public void setInterests(List<InterestDTOcreate> interests) {
		this.interests = interests;
	}

}
