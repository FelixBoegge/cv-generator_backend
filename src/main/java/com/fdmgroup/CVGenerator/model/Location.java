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
import lombok.Setter;

@Entity
@Table(name="Locations")
@Getter
@Setter
public class Location {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "locationgen")
	@SequenceGenerator(name = "locationgen", sequenceName = "location_id_seq", allocationSize = 1)
	@Column(name="location_id")
	private int id;
	
	@Column(name="location", unique = true)
	@NotNull(message = "Location cannot be null.")
	private String location;
	
	public Location() {}
	
	public Location(String location) {
		super();
		this.location=location;
	}
}
