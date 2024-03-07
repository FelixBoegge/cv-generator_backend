package com.fdmgroup.CVGenerator.model;

import org.hibernate.annotations.ColumnDefault;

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
	
	@Column(name="location_name", unique = true)
	@NotNull(message = "Location cannot be null.")
	private String locationName;
	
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
	
	@Column(name = "is_picture_mandatory", nullable = false)
	@ColumnDefault("false")
	private boolean isPictureMandatory;
}
