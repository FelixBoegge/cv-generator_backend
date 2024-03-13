package com.fdmgroup.CVGenerator.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="locations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Location {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "locationgen")
	@SequenceGenerator(name = "locationgen", sequenceName = "location_id_seq", allocationSize = 1)
	@Column(name="location_id")
	private int id;
	
	@Column(name="location_name", nullable = false, unique = true)
	@NotNull(message = "Please provide a location name.")
	private String locationName;
	
	@Column(name = "min_experiences", nullable = false)
	@NotNull(message = "Please provide a number for minimum experiences.")
	private int minExperience;
	
	@Column(name = "max_experiences", nullable = false)
	@NotNull(message = "Please provide a number for maximum experiences.")
	private int maxExperience;
	
	@Column(name = "min_educations", nullable = false)
	@NotNull(message = "Please provide a number for minimum educations.")
	private int minEducation;
	
	@Column(name = "max_educations", nullable = false)
	@NotNull(message = "Please provide a number for maximum educations.")
	private int maxEducation;
	
	@Column(name = "min_position_features", nullable = false)
	@NotNull(message = "Please provide a number for minimum position features per experience.")
	private int minPositionFeature;
	
	@Column(name = "max_position_features", nullable = false)
	@NotNull(message = "Please provide a number for maximum position features per experience.")
	private int maxPositionFeature;
	
	@Column(name = "min_key_modules", nullable = false)
	@NotNull(message = "Please provide a number for minimum key modules per education.")
	private int minKeyModule;
	
	@Column(name = "max_key_modules", nullable = false)
	@NotNull(message = "Please provide a number for maximum key modules per education.")
	private int maxKeyModule;
	
	@Column(name = "min_competences", nullable = false)
	@NotNull(message = "Please provide a number for minimum competences.")
	private int minCompetence;
	
	@Column(name = "max_competences", nullable = false)
	@NotNull(message = "Please provide a number for maximum competences.")
	private int maxCompetence;
	
	@Column(name = "min_certificates", nullable = false)
	@NotNull(message = "Please provide a number for minimum certificates.")
	private int minCertificate;
	
	@Column(name = "max_certificates", nullable = false)
	@NotNull(message = "Please provide a number for maximum certificates.")
	private int maxCertificate;
	
	@Column(name = "min_languages", nullable = false)
	@NotNull(message = "Please provide a number for minimum languages.")
	private int minLanguage;
	
	@Column(name = "max_languages", nullable = false)
	@NotNull(message = "Please provide a number for maximum languages.")
	private int maxLanguage;
	
	@Column(name = "min_interests", nullable = false)
	@NotNull(message = "Please provide a number for minimum interests.")
	private int minInterest;
	
	@Column(name = "max_interests", nullable = false)
	@NotNull(message = "Please provide a number for maximum interests.")
	private int maxInterest;
	
	@Column(name = "is_picture_mandatory", nullable = false)
	@NotNull(message = "Please provide a boolean for whether picture is mandatory.")
	private boolean isPictureMandatory;
}
