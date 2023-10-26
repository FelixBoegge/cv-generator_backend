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
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "Skill_Sets")
public class SkillSet {
	
	@Id
	@SequenceGenerator(name = "skillSet_id_gen", sequenceName = "skillSet_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "skillSet_id_gen")
	@Column(name = "skill_set_id")
	private int id;
	
	@NotBlank(message = "provide a name for the skill set")
	@Column(name = "name", unique = true, nullable = false)
	private String name;
	
//	@ElementCollection(targetClass = String.class)
//	@CollectionTable(name = "skills", joinColumns = @JoinColumn(name = "skill_set_id"))
//	@Column(name = "skill")
//	private List<String> skills;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "CV_id")
	private CVTemplate cvTemplate;
	
	public SkillSet() {}

	public SkillSet(String name, List<String> skills) {
		this.name = name;
//		this.skills = skills;
	}
	
//	public void addSkill(String skill) {
//		if (!this.getSkills().contains(skill)) {
//			this.getSkills().add(skill);
//		}
//	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

//	public List<String> getSkills() {
//		return skills;
//	}
//
//	public void setSkills(List<String> skills) {
//		this.skills = skills;
//	}

	@Override
	public String toString() {
		return "SkillSet: " + name;
	}
	
	
	
	
}
