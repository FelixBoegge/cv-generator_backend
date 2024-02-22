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
@Table(name = "experiences")
public class Experience {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "experiencegen")
	@SequenceGenerator(name = "experiencegen", sequenceName = "experience_id_seq", allocationSize = 1)
	@Column(name = "experience_id")
	private int id;
	
	@NotBlank(message = "Please provide a job title.")
	@Size(min = 2, max = 80, message = "Position must have 2-80 characters.")
	@Column(name = "job_title")
	private String jobTitle;
	
	@Column(name = "start_date", nullable = false)
	@NotNull(message = "Start date cannot be null.")
	private String startDate;
	
	@Column(name = "end_date", nullable = false)
	@NotNull(message = "Start date cannot be null.")
	private String endDate;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "experience_position_features", joinColumns = @JoinColumn(name = "experience_id"))
	@Column(name = "experience_position_features")
	private List<String> positionFeatures;
	
	@NotBlank(message = "Please provide a company name.")
	@Size(min = 2, max = 40, message = "Company name must have 2-40 characters.")
	@Column(name = "company_name", nullable = false)
	private String companyName;
	
	@NotBlank(message = "Please provide the place of the company.")
	@Size(min = 2, max = 64, message = "Company place must have 2-64 characters.")
	@Column(name = "company_place", nullable = false)
	private String companyPlace;
	
	
	public Experience(String jobTitle, String startDate, String endDate, List<String> positionsFeatures,
			String companyName, String companyPlace) {
		this.jobTitle = jobTitle;
		this.startDate = startDate;
		this.endDate = endDate;
		this.positionFeatures = positionsFeatures;
		this.companyName = companyName;
		this.companyPlace = companyPlace;
	}

}
