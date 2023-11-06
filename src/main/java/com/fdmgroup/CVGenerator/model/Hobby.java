package com.fdmgroup.CVGenerator.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "Hobbies")
public class Hobby {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "hobbygen")
	@SequenceGenerator(name = "hobbygen", sequenceName = "hobby_id_seq", allocationSize = 1)
	@Column(name = "hobby_id")
	private int id;

	@ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "CV_id")
	private CVTemplate cvTemplate;
	
	@ElementCollection(targetClass = String.class)
	@CollectionTable(name = "hobby_list", joinColumns = @JoinColumn(name = "hobby_id"))
	@Column(name = "hobby_list")
	private List<String> hobbyList;

	public Hobby() {}

	public Hobby(List<String> hobbyList) {
		this.hobbyList = hobbyList;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public CVTemplate getCvTemplate() {
		return cvTemplate;
	}

	public void setCvTemplate(CVTemplate cvTemplate) {
		this.cvTemplate = cvTemplate;
	}

	public List<String> getHobbyList() {
		return hobbyList;
	}

	public void setHobbyList(List<String> hobbyList) {
		this.hobbyList = hobbyList;
	}
	
	
}
