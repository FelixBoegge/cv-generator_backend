package com.fdmgroup.CVGenerator.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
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
	private CVTemplate cvTemplate;
	
	@NotBlank(message = "Please provide a degree.")
	@Size(min = 2, max = 20, message = "Degree must have 2-20 characters.")
	@Column(name = "degree", nullable = false)
	private String degree;
	
	@NotBlank(message = "Please provide a university name.")
	@Size(min = 2, max = 20, message = "University name must have 2-20 characters.")
	@Column(name = "university_name", nullable = false)
	private String universityName;
	
	@Column(name = "start_date", nullable = false)
	@NotNull(message = "Start date cannot be null.")
	@Temporal(TemporalType.DATE)
	@JsonFormat(pattern = "MM/yyyy")
	private Date startDate;
	
	@Column(name = "end_date", nullable = false)
	@NotNull(message = "Start date cannot be null.")
	@Temporal(TemporalType.DATE)
	@JsonFormat(pattern = "MM/yyyy")
	private Date endDate;
	
	@NotBlank(message = "Please provide a degree thesis.")
	@Size(min = 2, max = 200, message = "Degree thesis must have 2-200 characters.")
	@Column(name = "degree_thesis", nullable = false)
	private String degreeThesis;
	
//	@ElementCollection(targetClass = String.class)
//	@CollectionTable(name = "main_courses", joinColumns = @JoinColumn(name = "education_id"))
//	@Column(name = "main_course")
//	private List<String> mainCourses;

	public Education(String degree, String universityName, Date startDate, Date endDate, String degreeThesis,
			List<String> mainCourses) {
		super();
		this.degree = degree;
		this.universityName = universityName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.degreeThesis = degreeThesis;
//		this.mainCourses = mainCourses;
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
//	public List<String> getMainCourses() {
//		return mainCourses;
//	}
//	public void setMainCourses(List<String> mainCourses) {
//		this.mainCourses = mainCourses;
//	}
	
}
