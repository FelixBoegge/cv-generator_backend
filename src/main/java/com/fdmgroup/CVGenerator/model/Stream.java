package com.fdmgroup.CVGenerator.model;

import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="streams")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Stream {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "streamgen")
	@SequenceGenerator(name = "streamgen", sequenceName = "stream_id_seq", allocationSize = 1)
	@Column(name="stream_id")
	private int id;
	
	@Column(name="stream_name", nullable = false, unique = true)
	@NotNull(message = "Please provide a stream name.")
	private String streamName;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "stream_preset_training", joinColumns = @JoinColumn(name = "stream_id"))
	@Column(name = "stream_preset_training")
	private List<String> presetTraining;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "stream_preset_competences", joinColumns = @JoinColumn(name = "stream_id"))
	@Column(name = "stream_preset_competences")
	private List<String> presetCompetences;
}
