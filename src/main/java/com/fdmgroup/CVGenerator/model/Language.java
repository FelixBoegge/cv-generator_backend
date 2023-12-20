package com.fdmgroup.CVGenerator.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fdmgroup.CVGenerator.model.enums.LanguageLevel;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Languages")
public class Language {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "languagegen")
	@SequenceGenerator(name = "languagegen", sequenceName = "language_id_seq", allocationSize = 1)
	@Column(name = "language_id")
	private int id;
	
	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "CV_id")
	@JsonBackReference
	private CVTemplate cvTemplate;
	
	@NotBlank(message = "Please provide a language type.")
	@Size(min = 1, max = 20, message = "Language type must have 1-20 characters.")
	@Column(name = "language_type", nullable = false)
	private String languageType;
	
	@NotNull(message = "provide language level")
	@Column(name = "language_level")
	@Enumerated(EnumType.STRING)
	private LanguageLevel languageLevel;
	
	public Language() {}

	public Language(String languageType, LanguageLevel languageLevel) {
		this.languageType = languageType;
		this.languageLevel = languageLevel;
	}

	public int getId() {
		return id;
	}
	
	public LanguageLevel getLanguageLevel() {
		return languageLevel;
	}

	public void setLanguageLevel(LanguageLevel languageLevel) {
		this.languageLevel = languageLevel;
	}

	public void setId(int id) {
		this.id = id;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}

	public String getLanguageType() {
		return languageType;
	}

	public void setLanguageType(String languageType) {
		this.languageType = languageType;
	}
	
}
