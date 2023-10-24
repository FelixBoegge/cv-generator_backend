package com.fdmgroup.CVGenerator.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.SequenceGenerator;

@Entity
public class FDMTraining {
	
	@SequenceGenerator(name = "fdmTraining_id_gen", sequenceName = "fdmTraining_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "fdmTraining_id_gen")
	@Column(name = "FDM Training ID")
	private int id;

}
