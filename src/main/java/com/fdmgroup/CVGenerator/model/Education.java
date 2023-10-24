package com.fdmgroup.CVGenerator.model;

import java.util.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Education {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "educationgen")
	@SequenceGenerator(name = "educationgen", sequenceName = "education_id_seq", allocationSize = 1)
	@Column(name = "Education id.")
	private int id;
	@NotBlank(message = "Please provide a degree.")
	private String degree;
	@NotBlank(message = "Please provide a university name.")
	private String universityName;
	private Date startDate;
	private Date endDate;
	private String degreeThesis;
	private List<String> mainCourses;

	public Education(String degree, String universityName, Date startDate, Date endDate, String degreeThesis,
			List<String> mainCourses) {
		super();
		this.degree = degree;
		this.universityName = universityName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.degreeThesis = degreeThesis;
		this.mainCourses = mainCourses;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDegree() {
		return degree;
	}
	public void setDegree(String degree) {
		this.degree = degree;
	}
	public String getUniversityName() {
		return universityName;
	}
	public void setUniversityName(String universityName) {
		this.universityName = universityName;
	}
	public Date getStartDate() {
		return startDate;
	}
	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}
	public Date getEndDate() {
		return endDate;
	}
	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}
	public String getDegreeThesis() {
		return degreeThesis;
	}
	public void setDegreeThesis(String degreeThesis) {
		this.degreeThesis = degreeThesis;
	}
	public List<String> getMainCourses() {
		return mainCourses;
	}
	public void setMainCourses(List<String> mainCourses) {
		this.mainCourses = mainCourses;
	}
	
}
