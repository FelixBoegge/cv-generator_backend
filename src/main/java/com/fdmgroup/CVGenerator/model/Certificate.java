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
@Table(name = "Certificates")
public class Certificate {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "certificategen")
	@SequenceGenerator(name = "certificategen", sequenceName = "certificate_id_seq", allocationSize = 1)
	@Column(name = "certificate_id")
	private int id;

	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "CV_id")
	@JsonBackReference
	private CVTemplate cvTemplate;
	
	@NotBlank(message = "Please provide a certificate name.")
	@Size(min = 1, max = 25, message = "Degree must have 1-25 characters.")
	@Column(name = "certificate_name", nullable = false)
	private String certificateName;

	public Certificate() {}

	public Certificate(String certificateName) {
		this.certificateName = certificateName;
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

	public String getCertificateName() {
		return certificateName;
	}

	public void setCertificateName(String certificateName) {
		this.certificateName = certificateName;
	}
	
	
}
