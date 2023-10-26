package com.fdmgroup.CVGenerator.model;

import java.sql.Date;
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "FDM_Training")
public class FDMTraining {
	
	@Id
	@SequenceGenerator(name = "fdmTraining_id_gen", sequenceName = "fdmTraining_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "fdmTraining_id_gen")
	@Column(name = "fdm_training_id")
	private int id;
	
	@NotBlank(message = "provide a name for the FDM training")
	@Column(name = "name", unique = true, nullable = false)
	private String name;
	
	@Temporal(TemporalType.DATE)
	@JsonFormat(pattern = "MM/yyyy")
	@Column(name = "start_date", nullable = false)
	private Date startDate;
	
	@Temporal(TemporalType.DATE)
	@JsonFormat(pattern = "MM/yyyy")
	@Column(name = "end_date", nullable = false)
	private Date endDate;
	
//	@ElementCollection(targetClass = String.class)
//	@CollectionTable(name = "training_content", joinColumns = @JoinColumn(name = "fdm_training_id"))
//	@Column(name = "training_element")
//	private List<String> features;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "CV_id")
	private CVTemplate cvTemplate;

	public FDMTraining() {}

	public FDMTraining(String name, Date startDate, Date endDate, List<String> features) {
		this.name = name;
		this.startDate = startDate;
		this.endDate = endDate;
//		this.features = features;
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

//	public List<String> getFeatures() {
//		return features;
//	}
//
//	public void setFeatures(List<String> features) {
//		this.features = features;
//	}

	@Override
	public String toString() {
		return "FDMTraining: " + name;
	}

}
