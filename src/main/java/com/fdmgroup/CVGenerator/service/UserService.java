package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.repository.UserRepository;
import com.fdmgroup.CVGenerator.repository.UserRoleRepository;

@Service
public class UserService {
	
	private final UserRepository userRepo;
	private final UserRoleRepository userRoleRepo;

	public UserService(UserRepository userRepo, UserRoleRepository userRoleRepo) {
		this.userRepo = userRepo;
		this.userRoleRepo = userRoleRepo;
	}

	// Get all Users_______________________________________________________________________________
	public List<User> getAllUser() {
		return userRepo.findAll();
	}
	
	// Get User(s) by specifier____________________________________________________________________
	// id --> optUser
	public User getUserById(Long id) {
		Optional<User> optUserIdGet = userRepo.findById(id);
		if (optUserIdGet.isEmpty()) {
			throw new ResourceNotFoundException("User with id: " + id + " not found!");
		}
		return optUserIdGet.get();
	}
	
	// firstName & lastName --> List<User>
	public List<User> getUserByFistNameAndLastName(String firstName, String lastName) {
		List<User> userByFullName = userRepo.findByFirstNameAndLastName(firstName, lastName);
		return userByFullName;
	}
	
	// email --> optUser
	public User getUserByEmail(String email) {
		Optional<User> optUserEmailGet = userRepo.findByEmail(email);
		if (optUserEmailGet.isEmpty()) {
			throw new ResourceNotFoundException("User with email '" + email + "' not found");
		}
		return optUserEmailGet.get();
	}
	
	// role --> List<User>
	public List<User> getUserByRole(String role) {
		List<User> userByRole = userRepo.findByRole(userRoleRepo.findByRoleName(role));
		return userByRole;
	}
	
	// Add User____________________________________________________________________________________
	public User addUser(User user) {
		return userRepo.save(user);
	}
	
	// Update User by specifier____________________________________________________________________
	// id
	public User updateUserById(User user, Long id) {
		Optional<User> optUserIdUpdate = userRepo.findById(id);
		if (optUserIdUpdate.isEmpty()) {
			throw new ResourceNotFoundException("User with id: " + id + " not found!");
		}
		user.setId(id);
		return userRepo.save(user);
	}
	
	// email
	public User updateUserByEmail(User user, String email) {
		Optional<User> optUserEmailUpdate = userRepo.findByEmail(email);
		if (optUserEmailUpdate.isEmpty()) {
			throw new ResourceNotFoundException("User with email '" + email + "' not found");
		}
		user.setId(optUserEmailUpdate.get().getId());
		return userRepo.save(user);
	}
	
	// Delete User by specifier____________________________________________________________________
	// id
	public void deleteUserById(Long id) {
		Optional<User> optUserIdDelete = userRepo.findById(id);
		if (optUserIdDelete.isEmpty()) {
			throw new ResourceNotFoundException("User with id: " + id + " not found!");
		}
		userRepo.deleteById(id);
	}
	
	// email
	public void deleteUserByEmail(String email) {
		Optional<User> optUserEmailDelete = userRepo.findByEmail(email);
		if (optUserEmailDelete.isEmpty()) {
			throw new ResourceNotFoundException("User with email '" + email + "' not found");
		}
		userRepo.deleteByEmail(email);
	}

}
