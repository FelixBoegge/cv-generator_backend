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
	
	@NotBlank(message = "provide a name for the skill set")
	@Column(name = "Skill Name", unique = true, nullable = false)
	private String skillName;
	
	@Column(name = "Skills")
	private List<String> skills;
	
	public SkillSet() {}

	public SkillSet(String skillName, List<String> skills) {
		this.skillName = skillName;
		this.skills = skills;
	}
	
	public void addSkill(String skill) {
		if (!this.getSkills().contains(skill)) {
			this.getSkills().add(skill);
		}
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getSkillName() {
		return skillName;
	}

	public void setSkillName(String skillName) {
		this.skillName = skillName;
	}

	public List<String> getSkills() {
		return skills;
	}

	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	@Override
	public String toString() {
		return "SkillSet: " + skillName;
	}
	
	
	
	
}
