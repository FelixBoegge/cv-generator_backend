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

@Entity
@Table(name = "Stream_Specifics")
public class StreamSpecifics {
	
	@Id
	@SequenceGenerator(name = "stream_specifics_id_gen", sequenceName = "stream_specifics_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "stream_specifics_id_gen")
	@Column(name = "stream_specifics_id")
	private int id;
	
	@NotBlank(message = "provide a stream")
	@Column(name = "stream", unique = true, nullable = false)
	private String stream;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "training_content", joinColumns = @JoinColumn(name = "stream_specifics_id"))
	@Column(name = "training_element")
	private List<String> trainingFeatures;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "stream_specific_competences", joinColumns = @JoinColumn(name = "stream_specifics_id"))
	@Column(name = "stream_specific_competence")
	private List<String> presetCompetences;
	
	
	public StreamSpecifics() {}

	public StreamSpecifics(String stream, List<String> trainingFeatures, List<String> presetCompetences) {
		this.stream = stream;
		this.trainingFeatures = trainingFeatures;
		this.presetCompetences = presetCompetences;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getStream() {
		return stream;
	}

	public void setStream(String stream) {
		this.stream = stream;
	}

	public List<String> getTrainingFeatures() {
		return trainingFeatures;
	}

	public void setTrainingFeatures(List<String> trainingFeatures) {
		this.trainingFeatures = trainingFeatures;
	}

	public List<String> getPresetCompetences() {
		return presetCompetences;
	}

	public void setPresetCompetences(List<String> presetCompetences) {
		this.presetCompetences = presetCompetences;
	}


}
