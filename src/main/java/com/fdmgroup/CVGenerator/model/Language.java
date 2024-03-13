package com.fdmgroup.CVGenerator.model;

import com.fdmgroup.CVGenerator.model.enums.LanguageLevel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "languages")
public class Language {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "languagegen")
	@SequenceGenerator(name = "languagegen", sequenceName = "language_id_seq", allocationSize = 1)
	@Column(name = "language_id")
	private int id;
	
	@Column(name = "language_type", nullable = false)
	@NotNull(message = "Please provide a language type.")
	private String languageType;
	
	@Column(name = "language_level")
	@NotNull(message = "Please provide a language level.")
	@Enumerated(EnumType.STRING)
	private LanguageLevel languageLevel;
	

	public Language(String languageType, LanguageLevel languageLevel) {
		this.languageType = languageType;
		this.languageLevel = languageLevel;
	}
	
}
