package com.fdmgroup.CVGenerator.model;

import java.awt.Image;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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
	private List<Experience> experience;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	private List<Education> education;
	
	@OneToMany(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	private List<SkillSet> skills;
	
	@OneToOne(mappedBy = "cvTemplate", cascade = CascadeType.ALL)
	private FDMTraining fdmTraining;
	
	@NotBlank(message = "provide some hobbies or interests")
	@Size(min = 2, max = 512, message = "Hobbies must have 2-512 characters")
	@Column(name = "hobby")
	private String hobby;
	
//	@Column(name = "profile_picture")
//	private Image profilePicture;
	
	public CVTemplate() {}

	public CVTemplate(String firstName, String lastName, Stream stream, String profileText, List<Experience> experience,
			FDMTraining fdmTraining, List<Education> education, List<SkillSet> skills, String hobby,
			Image profilePicture) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.stream = stream;
		this.profileText = profileText;
		this.experience = experience;
		this.fdmTraining = fdmTraining;
		this.education = education;
		this.skills = skills;
		this.hobby = hobby;
//		this.profilePicture = profilePicture;
	}

	public void generateWord() {}
	
	public void generatePDF() {}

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

	public FDMTraining getFdmTraining() {
		return fdmTraining;
	}

	public void setFdmTraining(FDMTraining fdmTraining) {
		this.fdmTraining = fdmTraining;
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

	public String getHobby() {
		return hobby;
	}

	public void setHobby(String hobby) {
		this.hobby = hobby;
	}

//	public Image getProfilePicture() {
//		return profilePicture;
//	}
//
//	public void setProfilePicture(Image profilePicture) {
//		this.profilePicture = profilePicture;
//	}

	@Override
	public String toString() {
		return "CVTemplate [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + "]";
	}

}
