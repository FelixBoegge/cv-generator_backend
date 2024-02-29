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
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "educations")
public class Education {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "educationgen")
	@SequenceGenerator(name = "educationgen", sequenceName = "education_id_seq", allocationSize = 1)
	@Column(name = "education_id")
	private int id;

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
	@CollectionTable(name = "education_key_modules", joinColumns = @JoinColumn(name = "education_id"))
	@Column(name = "education_key_modules")
	private List<String> keyModules;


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

}
