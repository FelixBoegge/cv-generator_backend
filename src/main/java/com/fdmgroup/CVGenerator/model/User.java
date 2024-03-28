package com.fdmgroup.CVGenerator.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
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
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "users")
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_gen")
	@SequenceGenerator(name = "user_gen", sequenceName = "user_id_seq", allocationSize = 1)
	@Column(name="user_id")
	private int id;
	
	@Column(name = "first_name", nullable = false)
	@NotNull(message = "Please provide a first name.")
	private String firstName;

	@Column(name = "last_name", nullable = false)
	@NotNull(message = "Please provide a last name.")
	private String lastName;
	
	@Column(name = "email", nullable = false, unique = true)
	@NotNull(message = "Please provide an email.")
	private String email;
	
	@Column(name = "password", nullable = false)
	@NotNull(message = "Please provide a password.")
	private String password;
	
	@OneToOne(cascade = CascadeType.ALL, orphanRemoval= true)
	@JoinColumn(name = "profile_picture_id")
	private ProfilePicture profilePicture;
	
	@Column(name = "user_role", nullable = false)
	@NotNull(message = "Please provide a role.")
	private String role;
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<CVTemplate> cvs;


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
