package com.fdmgroup.CVGenerator.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_gen")
	@SequenceGenerator(name = "user_gen", sequenceName = "user_id_seq", allocationSize = 1)
	@Column(name="user_id")
	private Long id;
	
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
	@Column(name = "email", nullable = false, unique = true)
	private String email;
	
	@NotBlank(message = "provide password")
	@Size(min = 6, max = 64, message = "Password must have 6-64 characters")
	@Column(name = "password", nullable = false)
	@JsonIgnore
	private String password;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "user_role_id", nullable = false)
	@JsonBackReference
	private UserRole role;
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//	@JoinColumn(name = "user_id", nullable = false)
	@JsonManagedReference
	private List<CVTemplate> CVs;

	public User() {}

	public User(String firstName, String lastName, String email,  String password, UserRole role) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.role = role;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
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

	public List<CVTemplate> getCVs() {
		return CVs;
	}

	public void setCVs(List<CVTemplate> cVs) {
		CVs = cVs;
	}
	
	@Override
	public String toString() {
		return firstName + lastName + " - " + role;
	}
	
}
