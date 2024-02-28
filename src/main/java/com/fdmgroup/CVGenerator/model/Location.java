package com.fdmgroup.CVGenerator.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="Locations")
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
	
	@Column(name="location", unique = true)
	@NotNull(message = "Location cannot be null.")
	private String location;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JsonManagedReference
	@JoinColumn(name="properties_id", referencedColumnName = "min_max_number_inputs_id")
	private LocationDependentProperties dependentProperties;
}
