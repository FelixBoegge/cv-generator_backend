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
@Table(name = "Experience")
public class Experience {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "experiencegen")
	@SequenceGenerator(name = "experiencegen", sequenceName = "experience_id_seq", allocationSize = 1)
	
	@Column(name = "experience_id")
	private int id;
	
	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "CV_id")
	@JsonBackReference
	private CVTemplate cvTemplate;
	
	@NotBlank(message = "Please provide a position for the box with experience.")
	@Size(min = 2, max = 80, message = "Position must have 2-80 characters.")
	private String position;
	
	@Column(name = "start_date", nullable = false)
	@NotNull(message = "Start date cannot be null.")
	private String startDate;
	
	@Column(name = "end_date", nullable = false)
	@NotNull(message = "Start date cannot be null.")
	private String endDate;
	
//	@NotBlank(message = "Please provide a description.")
//	@Size(min = 2, max = 250, message = "Description must have 2-250 characters.")
//	private String description;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "position_features", joinColumns = @JoinColumn(name = "experience_id"))
	@Column(name = "position_feature")
	private List<String> positionsFeatures;
	
	@NotBlank(message = "Please provide a company name.")
	@Size(min = 2, max = 40, message = "Company name must have 2-40 characters.")
	@Column(name = "company_name", nullable = false)
	private String companyName;
	
	@NotBlank(message = "Please provide the place of the company.")
	@Size(min = 2, max = 64, message = "Company place must have 2-64 characters.")
	@Column(name = "company_place", nullable = false)
	private String companyPlace;
	
	public Experience() {}
	
	public Experience(String position, String startDate, String endDate, List<String> positionsFeatures,
			String companyName, String companyPlace) {
		this.position = position;
		this.startDate = startDate;
		this.endDate = endDate;
		this.positionsFeatures = positionsFeatures;
		this.companyName = companyName;
		this.companyPlace = companyPlace;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPosition() {
		return position;
	}

	public void setPosition(String position) {
		this.position = position;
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

	public List<String> getPositionsFeatures() {
		return positionsFeatures;
	}

	public void setPositionsFeatures(List<String> positionsFeatures) {
		this.positionsFeatures = positionsFeatures;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyPlace() {
		return companyPlace;
	}

	public void setCompanyPlace(String companyPlace) {
		this.companyPlace = companyPlace;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}
	
	
}
