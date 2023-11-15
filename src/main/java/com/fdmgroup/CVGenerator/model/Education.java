package com.fdmgroup.CVGenerator.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Education")
public class Education {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "educationgen")
	@SequenceGenerator(name = "educationgen", sequenceName = "education_id_seq", allocationSize = 1)
	@Column(name = "education_id")
	private int id;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "CV_id")
	@JsonBackReference
	private CVTemplate cvTemplate;

	@NotBlank(message = "Please provide a degree.")
	@Size(min = 2, max = 8, message = "Degree must have 2-8 characters.")
	@Column(name = "degree", nullable = false)
	private String degree;

	@NotBlank(message = "Please provide title of your studies")
	@Size(min = 2, max = 64, message = "Title of your studies must have 2-64 characters.")
	@Column(name = "study_title", nullable = false)
	private String studyTitle;

	@NotBlank(message = "Please provide a university name.")
	@Size(min = 2, max = 20, message = "University name must have 2-20 characters.")
	@Column(name = "university_name", nullable = false)
	private String universityName;

	@NotBlank(message = "Please provide the place where you studied.")
	@Size(min = 2, max = 64, message = "Place of study must have 2-64 characters.")
	@Column(name = "university_place")
	private String universityPlace;

	@Column(name = "start_date", nullable = false)
	@NotNull(message = "Start date cannot be null.")
	private String startDate;

	@Column(name = "end_date", nullable = false)
	@NotNull(message = "Start date cannot be null.")
	private String endDate;

	@NotBlank(message = "Please provide thesis title.")
	@Size(min = 2, max = 200, message = "Degree thesis must have 2-200 characters.")
	@Column(name = "thesis_title", nullable = false)
	private String thesisTitle;

	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "key_modules", joinColumns = @JoinColumn(name = "education_id"))
	@Column(name = "key_module")
	private List<String> keyModules;

	public Education() {
	}

	public Education(String degree, String studyTitle, String universityName, String universityPlace, String startDate,
			String endDate, String thesisTitle, List<String> keyModules) {
		this.degree = degree;
		this.studyTitle = studyTitle;
		this.universityName = universityName;
		this.universityPlace = universityPlace;
		this.startDate = startDate;
		this.endDate = endDate;
		this.thesisTitle = thesisTitle;
		this.keyModules = keyModules;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getStudyTitle() {
		return studyTitle;
	}

	public void setStudyTitle(String studyTitle) {
		this.studyTitle = studyTitle;
	}

	public String getUniversityName() {
		return universityName;
	}

	public void setUniversityName(String universityName) {
		this.universityName = universityName;
	}

	public String getUniversityPlace() {
		return universityPlace;
	}

	public void setUniversityPlace(String universityPlace) {
		this.universityPlace = universityPlace;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getThesisTitle() {
		return thesisTitle;
	}

	public void setThesisTitle(String thesisTitle) {
		this.thesisTitle = thesisTitle;
	}

	public List<String> getKeyModules() {
		return keyModules;
	}

	public void setKeyModules(List<String> keyModules) {
		this.keyModules = keyModules;
	}

}
