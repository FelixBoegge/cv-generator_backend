package com.fdmgroup.CVGenerator.DTO;

import com.fdmgroup.CVGenerator.model.CVTemplate;
import com.fdmgroup.CVGenerator.model.enums.LanguageLevel;

public class LanguageDTOcreate {
	
	private int id;
	private String languageType;
	private LanguageLevel languageLevel;
	private CVTemplate cvTemplate;
	
	public LanguageDTOcreate(int id, String languageType, LanguageLevel languageLevel, CVTemplate cvTemplate) {
		this.id = id;
		this.languageType = languageType;
		this.languageLevel = languageLevel;
		this.cvTemplate = cvTemplate;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getLanguageType() {
		return languageType;
	}

	public void setLanguageType(String languageType) {
		this.languageType = languageType;
	}

	public LanguageLevel getLanguageLevel() {
		return languageLevel;
	}

	public void setLanguageLevel(LanguageLevel languageLevel) {
		this.languageLevel = languageLevel;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}
	
}
