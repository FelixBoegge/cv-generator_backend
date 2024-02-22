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
@Table(name = "interests")
public class Interest {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "interestgen")
	@SequenceGenerator(name = "interestgen", sequenceName = "interest_id_seq", allocationSize = 1)
	@Column(name = "interest_id")
	private int id;

	@NotBlank(message = "Please provide a interest name.")
	@Size(min = 1, max = 64, message = "Interest must have 1-64 characters.")
	@Column(name = "interest_name", nullable = false)
	private String interestName;

	
	public Interest(String interestName) {
		this.interestName = interestName;
	}

}
