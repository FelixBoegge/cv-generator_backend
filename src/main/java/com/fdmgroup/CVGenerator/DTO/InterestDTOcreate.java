package com.fdmgroup.CVGenerator.DTO;

import com.fdmgroup.CVGenerator.model.CVTemplate;

public class InterestDTOcreate {
	
	private int id;
	private String interestName;
	private CVTemplate cvTemplate;
	
	public InterestDTOcreate(int id, String interestName, CVTemplate cvTemplate) {
		this.id = id;
		this.interestName = interestName;
		this.cvTemplate = cvTemplate;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getInterestName() {
		return interestName;
	}

	public void setInterestName(String interestName) {
		this.interestName = interestName;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}
	
}
