package com.fdmgroup.CVGenerator.model;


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
	private CVTemplate cvTemplate;

	private String certificateName;
	
	public Interest() {}

	public Interest(String certificateName) {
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
