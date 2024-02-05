package com.fdmgroup.CVGenerator.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fdmgroup.CVGenerator.model.enums.UserRole;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="Users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_gen")
	@SequenceGenerator(name = "user_gen", sequenceName = "user_id_seq", allocationSize = 1)
	@Column(name="user_id")
	private int id;
	
	@NotBlank(message = "provide first name")
	@Size(min = 2, max = 64, message = "First name must have 2-64 characters")
	@Column(name = "first_name", nullable = false)
	private String firstName;

	@NotBlank(message = "provide last name")
	@Size(min = 2, max = 64, message = "Last name must have 2-64 characters")
	@Column(name = "last_name", nullable = false)
	private String lastName;
	
	@NotBlank(message = "provide email address")
	@Size(min = 2, max = 64, message = "Email address must have 2-64 characters")
	@Column(name = "email", nullable = false)
	private String email;
	
	@NotBlank(message = "provide password")
	@Size(min = 6, max = 64, message = "Password must have 6-64 characters")
	@Column(name = "password", nullable = false)
	private String password;
	
	@NotNull(message = "provide user role")
	@Column(name = "user_role")
	@Enumerated(EnumType.STRING)
	private UserRole role;
	
//	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//	@JsonManagedReference
//	private List<CVTemplate> CVs;

	public User() {}

	public User(
			@NotBlank(message = "provide first name") @Size(min = 2, max = 64, message = "First name must have 2-64 characters") String firstName,
			@NotBlank(message = "provide last name") @Size(min = 2, max = 64, message = "Last name must have 2-64 characters") String lastName,
			@NotBlank(message = "provide email address") @Size(min = 2, max = 64, message = "Email address must have 2-64 characters") String email,
			@NotBlank(message = "provide password") @Size(min = 6, max = 64, message = "Password must have 6-64 characters") String password,
			@NotNull(message = "provide user role") UserRole role) {
//			List<CVTemplate> cVs) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.role = role;
//		CVs = cVs;
	}



	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public UserRole getRole() {
		return role;
	}

	public void setRole(UserRole role) {
		this.role = role;
	}

//	public List<CVTemplate> getCVs() {
//		return CVs;
//	}
//
//	public void setCVs(List<CVTemplate> cVs) {
//		CVs = cVs;
//	}
//	
}
