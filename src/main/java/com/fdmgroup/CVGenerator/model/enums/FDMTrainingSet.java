package com.fdmgroup.CVGenerator.model.enums;

import java.util.List;

public enum FDMTrainingSet
{
	TECHNICAL_TRAINING(List.of(
			"Professional Skills",
			"SQL",
			"Unix",
			"Java Fundamentals",
			"Java OOD Intermediate and Advanced",
			"Java Data Accesss",
			"Spring Framework",
			"Rest & Microservices",
			"React Framework",
			"Agile Project Management",
			"Group Project"
	)),
	BUSINESS_TRAINING(List.of(
			"Professional Skills",
			"SQL",
			"Excel VBA",
			"Project Management Office",
			"Requirements Engineering, Workshops and Business Process Modelling",
			"System Modelling Techniques, Testing, Benefits Realisation and Change Management",
			"Final Project",
			"Business Analysis Certification Preparation"
	));
	
	private List<String> skillList;
	
	FDMTrainingSet(List<String> skillList) {
		this.skillList = skillList;
	}
	
	public List<String> getSkills() {
		return skillList;
	}

	public static FDMTrainingSet getFDMTrainingForStream(Stream stream) {
		if (Stream.TECHNICAL.equals(stream)) {
			return TECHNICAL_TRAINING;
		} else if (Stream.BUSINESS.equals(stream)) {
			return BUSINESS_TRAINING;
		}
		return null;
	}

}


