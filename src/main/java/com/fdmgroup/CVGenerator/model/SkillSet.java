package com.fdmgroup.CVGenerator.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "Skill Sets")
public class SkillSet {
	
	@Id
	@SequenceGenerator(name = "skillSet_id_gen", sequenceName = "skillSet_id_seq", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "skillSet_id_gen")
	@Column(name = "Skill Set ID")
	private int id;
	
	@NotBlank(message = "provide a category name for the skill set")
	@Column(name = "Skill Category", unique = true, nullable = false)
	private String skillCategory;
	
	@Column(name = "Skills")
	private List<String> skills;
	
	public SkillSet() {}

	public SkillSet(String skillCategory, List<String> skills) {
		this.skillCategory = skillCategory;
		this.skills = skills;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSkillCategory() {
		return skillCategory;
	}

	public void setSkillCategory(String skillCategory) {
		this.skillCategory = skillCategory;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	@Override
	public String toString() {
		return "SkillSet " + skillCategory;
	}
	
	
	
	
}
