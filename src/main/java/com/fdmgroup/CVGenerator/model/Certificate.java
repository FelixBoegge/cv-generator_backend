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
@Table(name = "certificates")
public class Certificate {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "certificategen")
	@SequenceGenerator(name = "certificategen", sequenceName = "certificate_id_seq", allocationSize = 1)
	@Column(name = "certificate_id")
	private int id;

	@Column(name = "certificate_name", nullable = false)
	@NotNull(message = "Please provide a certificate name.")
	private String certificateName;


	public Certificate(String certificateName) {
		this.certificateName = certificateName;
	}

}
