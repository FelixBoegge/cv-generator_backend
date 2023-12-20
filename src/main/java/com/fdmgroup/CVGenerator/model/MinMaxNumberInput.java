package com.fdmgroup.CVGenerator.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "Min_Max_Number_Inputs")
public class MinMaxNumberInput {

	@Id
	@SequenceGenerator(name = "min_max_number_inputs_id_gen", sequenceName = "min_max_number_inputs_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "min_max_number_inputs_id_gen")
	@Column(name = "min_max_number_inputs_id")
	private int id;

	private int minExperience;
	private int maxExperience;
	private int minEducation;
	private int maxEducation;
	private int minPositionFeature;
	private int maxPositionFeature;
	private int minKeyModule;
	private int maxKeyModule;
	private int minCompetence;
	private int maxCompetence;
	private int minCertificate;
	private int maxCertificate;
	private int minLanguage;
	private int maxLanguage;
	private int minInterest;
	private int maxInterest;

	public MinMaxNumberInput() {}

	public MinMaxNumberInput(int minExperience, int maxExperience, int minEducation, int maxEducation,
			int minPositionFeature, int maxPositionFeature, int minKeyModule, int maxKeyModule, int minCompetence,
			int maxCompetence, int minCertificate, int maxCertificate, int minLanguage, int maxLanguage, int minInterest,
			int maxInterest) {
		this.minExperience = minExperience;
		this.maxExperience = maxExperience;
		this.minEducation = minEducation;
		this.maxEducation = maxEducation;
		this.minPositionFeature = minPositionFeature;
		this.maxPositionFeature = maxPositionFeature;
		this.minKeyModule = minKeyModule;
		this.maxKeyModule = maxKeyModule;
		this.minCompetence = minCompetence;
		this.maxCompetence = maxCompetence;
		this.minCertificate = minCertificate;
		this.maxCertificate = maxCertificate;
		this.minLanguage = minLanguage;
		this.maxLanguage = maxLanguage;
		this.minInterest = minInterest;
		this.maxInterest = maxInterest;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getMinExperience() {
		return minExperience;
	}

	public void setMinExperience(int minExperience) {
		this.minExperience = minExperience;
	}

	public int getMaxExperience() {
		return maxExperience;
	}

	public void setMaxExperience(int maxExperience) {
		this.maxExperience = maxExperience;
	}

	public int getMinEducation() {
		return minEducation;
	}

	public void setMinEducation(int minEducation) {
		this.minEducation = minEducation;
	}

	public int getMaxEducation() {
		return maxEducation;
	}

	public void setMaxEducation(int maxEducation) {
		this.maxEducation = maxEducation;
	}

	public int getMinPositionFeature() {
		return minPositionFeature;
	}

	public void setMinPositionFeature(int minPositionFeature) {
		this.minPositionFeature = minPositionFeature;
	}

	public int getMaxPositionFeature() {
		return maxPositionFeature;
	}

	public void setMaxPositionFeature(int maxPositionFeature) {
		this.maxPositionFeature = maxPositionFeature;
	}

	public int getMinKeyModule() {
		return minKeyModule;
	}

	public void setMinKeyModule(int minKeyModule) {
		this.minKeyModule = minKeyModule;
	}

	public int getMaxKeyModule() {
		return maxKeyModule;
	}

	public void setMaxKeyModule(int maxKeyModule) {
		this.maxKeyModule = maxKeyModule;
	}

	public int getMinCompetence() {
		return minCompetence;
	}

	public void setMinCompetence(int minCompetence) {
		this.minCompetence = minCompetence;
	}

	public int getMaxCompetence() {
		return maxCompetence;
	}

	public void setMaxCompetence(int maxCompetence) {
		this.maxCompetence = maxCompetence;
	}

	public int getMinCertificate() {
		return minCertificate;
	}

	public void setMinCertificate(int minCertificate) {
		this.minCertificate = minCertificate;
	}

	public int getMaxCertificate() {
		return maxCertificate;
	}

	public void setMaxCertificate(int maxCertificate) {
		this.maxCertificate = maxCertificate;
	}

	public int getMinLanguage() {
		return minLanguage;
	}

	public void setMinLanguage(int minLanguage) {
		this.minLanguage = minLanguage;
	}

	public int getMaxLanguage() {
		return maxLanguage;
	}

	public void setMaxLanguage(int maxLanguage) {
		this.maxLanguage = maxLanguage;
	}

	public int getMinInterest() {
		return minInterest;
	}

	public void setMinInterest(int minInterest) {
		this.minInterest = minInterest;
	}

	public int getMaxInterest() {
		return maxInterest;
	}

	public void setMaxInterest(int maxInterest) {
		this.maxInterest = maxInterest;
	}

}
