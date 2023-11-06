package com.fdmgroup.CVGenerator.model;

import java.util.List;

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
	private CVTemplate cvTemplate;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "certificate_list", joinColumns = @JoinColumn(name = "certificate_id"))
	@Column(name = "certificate_list")
	private List<String> certificateList;

	public Certificate() {}
	
	public Certificate(List<String> certificateList) {
		this.certificateList = certificateList;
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

	public List<String> getCertificateList() {
		return certificateList;
	}

	public void setCertificateList(List<String> certificateList) {
		this.certificateList = certificateList;
	}

	
}
