package com.fdmgroup.CVGenerator.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "User_Roles")
public class UserRole {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_role_gen")
	@SequenceGenerator(name = "user_role_gen", sequenceName = "user_role_id_seq", allocationSize = 1)
	@Column(name="user_role_id")
	private int id;
	
	@NotBlank(message = "provide role name")
	@Size(min = 2, max = 32, message = "Role name must have 2-32 characters")
	@Column(name = "role_name", nullable = false)
	private String roleName;
	
	@OneToMany(mappedBy = "role", cascade = CascadeType.ALL)
//	@JoinColumn(name = "user_id")
	@JsonManagedReference
	private List<User> Users;

	public UserRole() {}

	public UserRole(String roleName) {
		this.roleName = roleName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	
	
	

}
