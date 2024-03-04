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
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * @deprecated use Stream
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "stream_specifics")
public class StreamDependentProperties {
	
	@Id
	@SequenceGenerator(name = "stream_specifics_id_gen", sequenceName = "stream_specifics_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "stream_specifics_id_gen")
	@Column(name = "stream_specifics_id")
	private int id;
	
	@NotBlank(message = "provide a stream")
	@Column(name = "stream", unique = true, nullable = false)
	private String stream;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "stream_specifics_training_features", joinColumns = @JoinColumn(name = "stream_specifics_id"))
	@Column(name = "stream_specifics_training_features")
	private List<String> trainingFeatures;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "stream_specifics_preset_competences", joinColumns = @JoinColumn(name = "stream_specifics_id"))
	@Column(name = "stream_specifics_preset_competences")
	private List<String> presetCompetences;
	

	public StreamDependentProperties(String stream, List<String> trainingFeatures, List<String> presetCompetences) {
		this.stream = stream;
		this.trainingFeatures = trainingFeatures;
		this.presetCompetences = presetCompetences;
	}

}
