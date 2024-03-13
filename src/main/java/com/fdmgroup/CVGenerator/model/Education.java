package com.fdmgroup.CVGenerator.model;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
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

	@Column(name = "degree", nullable = false)
	@NotNull(message = "Please provide a degree.")
	private String degree;

	@Column(name = "study_title", nullable = false)
	@NotNull(message = "Please provide a study title.")
	private String studyTitle;

	@Column(name = "university_name", nullable = false)
	@NotNull(message = "Please provide a university name.")
	private String universityName;

	@Column(name = "university_place")
	@NotNull(message = "Please provide a university place.")
	private String universityPlace;

	@Column(name = "start_date", nullable = false)
	@NotNull(message = "Please proivde a start date.")
	private String startDate;

	@Column(name = "end_date", nullable = false)
	@NotNull(message = "Please provide an end date.")
	private String endDate;

	@Column(name = "thesis_title", nullable = false)
	@NotNull(message = "Please provide a thesis title.")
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
