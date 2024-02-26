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
@Table(name="Streams")
@Getter
@Setter
public class Stream {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "streamgen")
	@SequenceGenerator(name = "streamgen", sequenceName = "stream_id_seq", allocationSize = 1)
	@Column(name="stream_id")
	private int id;
	
	@Column(name="stream", unique = true)
	@NotNull(message = "Stream cannot be null.")
	private String stream;
	
	public Stream() {}
	
	public Stream(String stream) {
		super();
		this.stream=stream;
	}
}
