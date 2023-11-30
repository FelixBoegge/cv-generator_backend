package com.fdmgroup.CVGenerator.DTO;

import java.util.List;

import com.fdmgroup.CVGenerator.model.CVTemplate;

public class EducationDTOcreate {
	
	private int id;
	private String degree;
	private String studyTitle;
	private String universityName;
	private String universityPlace;
	private String thesisTitle;
	private String startDate;
	private String endDate;
	private CVTemplate cvTemplate;
	private List<String> keyModules;
	
	public EducationDTOcreate(int id, String degree, String studyTitle, String universityName, String universityPlace,
			String thesisTitle, String startDate, String endDate, CVTemplate cvTemplate, List<String> keyModules) {
		this.id = id;
		this.degree = degree;
		this.studyTitle = studyTitle;
		this.universityName = universityName;
		this.universityPlace = universityPlace;
		this.thesisTitle = thesisTitle;
		this.startDate = startDate;
		this.endDate = endDate;
		this.cvTemplate = cvTemplate;
		this.keyModules = keyModules;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getStudyTitle() {
		return studyTitle;
	}

	public void setStudyTitle(String studyTitle) {
		this.studyTitle = studyTitle;
	}

	public String getUniversityName() {
		return universityName;
	}

	public void setUniversityName(String universityName) {
		this.universityName = universityName;
	}

	public String getUniversityPlace() {
		return universityPlace;
	}

	public void setUniversityPlace(String universityPlace) {
		this.universityPlace = universityPlace;
	}

	public String getThesisTitle() {
		return thesisTitle;
	}

	public void setThesisTitle(String thesisTitle) {
		this.thesisTitle = thesisTitle;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}

	public List<String> getKeyModules() {
		return keyModules;
	}

	public void setKeyModules(List<String> keyModules) {
		this.keyModules = keyModules;
	}
	
}
