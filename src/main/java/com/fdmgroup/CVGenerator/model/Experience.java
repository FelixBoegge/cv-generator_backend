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
@Table(name = "experiences")
public class Experience {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "experiencegen")
	@SequenceGenerator(name = "experiencegen", sequenceName = "experience_id_seq", allocationSize = 1)
	@Column(name = "experience_id")
	private int id;
	
	@Column(name = "job_title", nullable = false)
	@NotNull(message = "Please provide a job title.")
	private String jobTitle;
	
	@Column(name = "start_date", nullable = false)
	@NotNull(message = "Please provide a start date.")
	private String startDate;
	
	@Column(name = "end_date", nullable = false)
	@NotNull(message = "Please provide an end date.")
	private String endDate;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "experience_position_features", joinColumns = @JoinColumn(name = "experience_id"))
	@Column(name = "experience_position_features")
	private List<String> positionFeatures;
	
	@Column(name = "company_name", nullable = false)
	@NotNull(message = "Please provide a company name.")
	private String companyName;
	
	@Column(name = "company_place", nullable = false)
	@NotNull(message = "Please provide a company place.")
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
