package com.fdmgroup.CVGenerator.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "users")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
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
	@Column(name = "email", nullable = false, unique = true)
	private String email;
	
	@NotBlank(message = "provide password")
	@Size(min = 6, max = 64, message = "Password must have 6-64 characters")
	@Column(name = "password", nullable = false)
//	@JsonIgnore
	private String password;
	
	@OneToOne(cascade = CascadeType.ALL, orphanRemoval= true)
	@JoinColumn(name = "user_id")
	private ProfilePicture profilePicture;
	
	@NotBlank(message = "provide user role")
	@Size(min = 2, max = 32, message = "User role must have 2-32 characters")
	@Column(name = "user_role", nullable = false)
	private String role;
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
//	@JsonManagedReference
	private List<CVTemplate> cvs;

	public User() {}

	public User(String firstName, String lastName, String email,  String password, String role) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.role = role;
	}

	@Override
	public String toString() {
		return firstName + " " + lastName + " - " + role;
	}
	
}
