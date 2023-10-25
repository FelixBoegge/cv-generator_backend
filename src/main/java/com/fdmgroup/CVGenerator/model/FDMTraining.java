package com.fdmgroup.CVGenerator.model;

import java.sql.Date;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "FDM Training")
public class FDMTraining {
	
	@SequenceGenerator(name = "fdmTraining_id_gen", sequenceName = "fdmTraining_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "fdmTraining_id_gen")
	@Column(name = "FDM_Training_ID")
	private int id;
	
	@NotBlank(message = "provide a name for the FDM training")
	@Column(name = "Name", unique = true, nullable = false)
	private String name;
	
	private Date startDate;
	
	private Date endDate;
	
	@Column(name = "Training_Content")
	private List<String> features;
	
	@OneToOne
	@JoinColumn(name = "cvTemplate_id")
	private CVTemplate cvTemplate;

	public FDMTraining() {}

	public FDMTraining(String name, Date startDate, Date endDate, List<String> features) {
		this.name = name;
		this.startDate = startDate;
		this.endDate = endDate;
		this.features = features;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public List<String> getFeatures() {
		return features;
	}

	public void setFeatures(List<String> features) {
		this.features = features;
	}

	@Override
	public String toString() {
		return "FDMTraining: " + name;
	}

}
