package com.fdmgroup.CVGenerator.model;


import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Interests")
public class Interest {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "interestgen")
	@SequenceGenerator(name = "interestgen", sequenceName = "interest_id_seq", allocationSize = 1)
	@Column(name = "interest_id")
	private int id;
	
	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "CV_id")
	@JsonBackReference
	private CVTemplate cvTemplate;

	@NotBlank(message = "Please provide a interest name.")
	@Size(min = 1, max = 64, message = "Interest must have 1-64 characters.")
	@Column(name = "interest_name", nullable = false)
	private String interestName;
	
	public Interest() {}

	public Interest(String interestName) {
		this.interestName = interestName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}

	public String getInterestName() {
		return interestName;
	}

	public void setCertificateName(String interestName) {
		this.interestName = interestName;
	}

}
