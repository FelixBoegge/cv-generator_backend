package com.fdmgroup.CVGenerator.DTO;

import com.fdmgroup.CVGenerator.model.CVTemplate;

public class CompetenceDTOcreate {
	
	private int id;
	private String competenceName;
	private CVTemplate cvTemplate;
	
	public CompetenceDTOcreate(int id, String competenceName, CVTemplate cvTemplate) {
		this.id = id;
		this.competenceName = competenceName;
		this.cvTemplate = cvTemplate;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCompetenceName() {
		return competenceName;
	}

	public void setCompetenceName(String competenceName) {
		this.competenceName = competenceName;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}
	
}
