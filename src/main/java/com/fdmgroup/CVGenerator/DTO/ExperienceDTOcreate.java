package com.fdmgroup.CVGenerator.DTO;

import java.util.List;

import com.fdmgroup.CVGenerator.model.CVTemplate;

public class ExperienceDTOcreate {
	
	private int id;
	private String jobTitle;
	private String companyName;
	private String companyPlace;
	private String startDate;
	private String endDate;
	private CVTemplate cvTemplate;
	private List<String> positionFeatures;
	
	public ExperienceDTOcreate(int id, String jobTitle, String companyName, String companyPlace, String startDate,
			String endDate, CVTemplate cvTemplate, List<String> positionFeatures) {
		this.id = id;
		this.jobTitle = jobTitle;
		this.companyName = companyName;
		this.companyPlace = companyPlace;
		this.startDate = startDate;
		this.endDate = endDate;
		this.cvTemplate = cvTemplate;
		this.positionFeatures = positionFeatures;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getJobTitle() {
		return jobTitle;
	}

	public void setJobTitle(String jobTitle) {
		this.jobTitle = jobTitle;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyPlace() {
		return companyPlace;
	}

	public void setCompanyPlace(String companyPlace) {
		this.companyPlace = companyPlace;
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

	public List<String> getPositionFeatures() {
		return positionFeatures;
	}

	public void setPositionFeatures(List<String> positionFeatures) {
		this.positionFeatures = positionFeatures;
	}

}
