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
public class Experience {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "experiencegen")
	@SequenceGenerator(name = "experiencegen", sequenceName = "experience_id_seq", allocationSize = 1)
	@Column(name = "Experience id.")
	private int id;
	@NotBlank(message = "Please provide a position for the box with experience.")
	private String position;
	private Date startDate;
	private Date endDate;
	@NotBlank(message = "Please provide a description.")
	private String description;
	private List<String> positionsFeatures;
	@NotBlank(message = "Please provide a company name.")
	private String companyName;
	
	public Experience(String position, Date startDate, Date endDate, String description, List<String> positionsFeatures,
			String companyName) {
		super();
		this.position = position;
		this.startDate = startDate;
		this.endDate = endDate;
		this.description = description;
		this.positionsFeatures = positionsFeatures;
		this.companyName = companyName;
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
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
	
}
