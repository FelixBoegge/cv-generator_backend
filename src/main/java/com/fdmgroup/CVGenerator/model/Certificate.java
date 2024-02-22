package com.fdmgroup.CVGenerator.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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
	
	@NotBlank(message = "Please provide a certificate name.")
	@Size(min = 1, max = 25, message = "Degree must have 1-25 characters.")
	@Column(name = "certificate_name", nullable = false)
	private String certificateName;


	public Certificate(String certificateName) {
		this.certificateName = certificateName;
	}

}
