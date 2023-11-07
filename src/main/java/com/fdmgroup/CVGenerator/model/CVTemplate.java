package com.fdmgroup.CVGenerator.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "CV_Template")
public class CVTemplate {

	@Id
	@SequenceGenerator(name = "CVTemplate_id_gen", sequenceName = "CVTemplate_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CVTemplate_id_gen")
	@Column(name = "CV_id")
	private int id;

	@NotBlank(message = "provide first name")
	@Size(min = 2, max = 64, message = "First name must have 2-64 characters")
	@Column(name = "first_name", nullable = false)
	private String firstName;

	@NotBlank(message = "provide last name")
	@Size(min = 2, max = 64, message = "Last name must have 2-64 characters")
	@Column(name = "last_name", nullable = false)
	private String lastName;

	@NotBlank(message = "provide stream")
	@Column(name = "stream")
	@Enumerated(EnumType.STRING)
	private Stream stream;

	@NotBlank(message = "provide a profile text")
	@Size(min = 2, max = 1024, message = "Profile text must have 2-1024 characters")
	@Column(name = "profile")
	private String profileText;

	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Experience> experience;

	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Education> education;

	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<SkillSet> skills;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Certificate> certificate;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Hobby> hobby;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Interest> interest;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Competence> competence;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	@JsonManagedReference
	private List<Language> language;

//	@NotBlank(message = "provide fdm training")
//	@Column(name = "fdm_training")
//	@Enumerated(EnumType.STRING)
//	private Stream fdmTraining;

//	@OneToOne(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
//	private FDMTraining fdmTraining;

//	@NotBlank(message = "provide some hobbies or interests")
//	@Size(min = 2, max = 512, message = "Hobbies must have 2-512 characters")
//	@Column(name = "hobby")
//	private String hobby;

	@Lob
	@Column(name = "profile_picture")
	private byte[] profilePicture;

	public CVTemplate() {
	}

	public CVTemplate(String firstName, String lastName, Stream stream, String profileText, List<Experience> experience,
			List<Education> education, List<SkillSet> skills, List<Certificate> certificate, List<Hobby> hobby,
			List<Interest> interest, List<Competence> competence, List<Language> language, byte[] profilePicture) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.stream = stream;
		this.profileText = profileText;
		this.experience = experience;
		this.education = education;
		this.skills = skills;
		this.profilePicture = profilePicture;
		this.certificate = certificate;
		this.interest = interest;
		this.competence = competence;
		this.hobby = hobby;
		this.language = language;
	}

	public void generateWord() {
	}

	public void generatePDF() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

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

	public Stream getStream() {
		return stream;
	}

	public void setStream(Stream stream) {
		this.stream = stream;
	}

	public String getProfileText() {
		return profileText;
	}

	public void setProfileText(String profileText) {
		this.profileText = profileText;
	}

	public List<Experience> getExperience() {
		return experience;
	}

	public void setExperience(List<Experience> experience) {
		this.experience = experience;
	}

	public List<Education> getEducation() {
		return education;
	}

	public void setEducation(List<Education> education) {
		this.education = education;
	}

	public List<SkillSet> getSkills() {
		return skills;
	}

	public void setSkills(List<SkillSet> skills) {
		this.skills = skills;
	}

	public byte[] getProfilePicture() {
		return profilePicture;
	}

	public void setProfilePicture(byte[] profilePicture) {
		this.profilePicture = profilePicture;
	}
	
	public List<Certificate> getCertificate() {
		return certificate;
	}

	public void setCertificate(List<Certificate> certificate) {
		this.certificate = certificate;
	}

	public List<Hobby> getHobby() {
		return hobby;
	}

	public void setHobby(List<Hobby> hobby) {
		this.hobby = hobby;
	}

	public List<Interest> getInterest() {
		return interest;
	}

	public void setInterest(List<Interest> interest) {
		this.interest = interest;
	}

	public List<Competence> getCompetence() {
		return competence;
	}

	public void setCompetence(List<Competence> competence) {
		this.competence = competence;
	}

	public List<Language> getLanguage() {
		return language;
	}

	public void setLanguage(List<Language> language) {
		this.language = language;
	}

	@Override
	public String toString() {
		return "CVTemplate [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + "]";
	}

}
