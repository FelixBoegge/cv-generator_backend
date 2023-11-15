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
@Table(name = "Competences")
public class Competence {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "competencegen")
	@SequenceGenerator(name = "competencegen", sequenceName = "competence_id_seq", allocationSize = 1)
	@Column(name = "competence_id")
	private int id;
	
	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "CV_id")
	@JsonBackReference
	private CVTemplate cvTemplate;
	
	@NotBlank(message = "Please provide a competence name.")
	@Size(min = 1, max = 40, message = "Competence name must have 1-40 characters.")
	@Column(name = "competence_name", nullable = false)
	private String competenceName;
	
	public Competence() {}
	
	public Competence(String competenceName) {
		this.competenceName = competenceName;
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

	public String getCompetenceName() {
		return competenceName;
	}

	public void setCompetenceName(String competenceName) {
		this.competenceName = competenceName;
	}
	
	
}
