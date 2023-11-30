package com.fdmgroup.CVGenerator.DTO;

import com.fdmgroup.CVGenerator.model.CVTemplate;

public class CertificateDTOcreate {
	
	private int id;
	private String certificateName;
	private CVTemplate cvTemplate;
	
	public CertificateDTOcreate() {}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCertificateName() {
		return certificateName;
	}

	public void setCertificateName(String certificateName) {
		this.certificateName = certificateName;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}
	
}
