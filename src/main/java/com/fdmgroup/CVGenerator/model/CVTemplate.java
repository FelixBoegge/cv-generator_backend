package com.fdmgroup.CVGenerator.model;

import java.awt.Image;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@MappedSuperclass
public abstract class CVTemplate {
	
	@Id
	@SequenceGenerator(name = "CVTemplate_id_gen", sequenceName = "CVTemplate_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CVTemplate_id_gen")
	@Column(name = "CV ID")
	private int id;
	
	@NotBlank(message = "provide first name")
	@Size(min = 2, max = 64, message = "First name must have 2-64 characters")
	@Column(name = "First Name", nullable = false)
	private String firstName;
	
	@NotBlank(message = "provide last name")
	@Size(min = 2, max = 64, message = "Last name must have 2-64 characters")
	@Column(name = "Last Name", nullable = false)
	private String lastName;
	
	@NotBlank(message = "provide stream")
	@Column(name = "Stream")
	private Enum<?> stream;
	
	@NotBlank(message = "provide a profile text")
	@Size(min = 2, max = 1024, message = "Profile text must have 2-1024 characters")
	@Column(name = "Profile")
	private String profileText;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "Experience")
	private List<Experience> experience;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "FDM Training")
	private FDMTraining fdmTraining;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name = "Education")
	private List<Education> education;
	
	@OneToMany(cascade = CascadeType.ALL)
	@Column(name = "Skills")
	private List<SkillSet> skills;
	
	@NotBlank(message = "provide some hobbies or interests")
	@Size(min = 2, max = 512, message = "Hobbies must have 2-512 characters")
	@Column(name = "Hobby")
	private String hobby;
	
	@Column(name = "Profile Picture")
	private Image profilePicture;
	
	public CVTemplate() {}

	public CVTemplate(String firstName, String lastName, Enum<?> stream, String profileText, List<Experience> experience,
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
		this.profilePicture = profilePicture;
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

	public Enum<?> getStream() {
		return stream;
	}

	public void setStream(Enum<?> stream) {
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

	public Image getProfilePicture() {
		return profilePicture;
	}

	public void setProfilePicture(Image profilePicture) {
		this.profilePicture = profilePicture;
	}

	@Override
	public String toString() {
		return "CVTemplate [id=" + id + ", firstName=" + firstName + ", lastName=" + lastName + "]";
	}

}
