package com.fdmgroup.CVGenerator.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "min_max_number_inputs")
public class MinMaxNumberInput {

	@Id
	@SequenceGenerator(name = "min_max_number_inputs_id_gen", sequenceName = "min_max_number_inputs_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "min_max_number_inputs_id_gen")
	@Column(name = "min_max_number_inputs_id")
	private int id;

	@Column(name = "min_experiences", nullable = false)
	private int minExperience;
	
	@Column(name = "max_experiences", nullable = false)
	private int maxExperience;
	
	@Column(name = "min_educations", nullable = false)
	private int minEducation;
	
	@Column(name = "max_educations", nullable = false)
	private int maxEducation;
	
	@Column(name = "min_position_features", nullable = false)
	private int minPositionFeature;
	
	@Column(name = "max_position_features", nullable = false)
	private int maxPositionFeature;
	
	@Column(name = "min_key_modules", nullable = false)
	private int minKeyModule;
	
	@Column(name = "max_key_modules", nullable = false)
	private int maxKeyModule;
	
	@Column(name = "min_competences", nullable = false)
	private int minCompetence;
	
	@Column(name = "max_competences", nullable = false)
	private int maxCompetence;
	
	@Column(name = "min_certificates", nullable = false)
	private int minCertificate;
	
	@Column(name = "max_certificates", nullable = false)
	private int maxCertificate;
	
	@Column(name = "min_languages", nullable = false)
	private int minLanguage;
	
	@Column(name = "max_languages", nullable = false)
	private int maxLanguage;
	
	@Column(name = "min_interests", nullable = false)
	private int minInterest;
	
	@Column(name = "max_interests", nullable = false)
	private int maxInterest;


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
	
}
