package com.fdmgroup.CVGenerator.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "competences")
public class Competence {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "competencegen")
	@SequenceGenerator(name = "competencegen", sequenceName = "competence_id_seq", allocationSize = 1)
	@Column(name = "competence_id")
	private int id;
	
	@Column(name = "competence_name", nullable = false)
	@NotNull(message = "Please provide a competence name.")
	private String competenceName;
	
	
	public Competence(String competenceName) {
		this.competenceName = competenceName;
	}

}
