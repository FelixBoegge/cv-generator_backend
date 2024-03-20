package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.DTO.UserUpdateDataDTO;
import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.repository.UserRepository;

import lombok.RequiredArgsConstructor;

/**
 * UserService retrieves Users from database.
 */
@Service
@RequiredArgsConstructor
public class UserService {
	
	private final UserRepository userRepo;

	// Get all Users_______________________________________________________________________________
	public List<User> getAllUsers() {
		return userRepo.findAll();
	}
	
	// Get User(s) by specifier____________________________________________________________________
	// id --> optUser
	public User getUserById(int id) {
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
		System.out.printf("user Email in get:", email);
		Optional<User> optUserEmailGet = userRepo.findByEmail(email);
		if (optUserEmailGet.isEmpty()) {
			throw new ResourceNotFoundException("User with email '" + email + "' not found");
		}
		return optUserEmailGet.get();
	}
	
	// role --> List<User>
	public List<User> getUserByRole(String role) {
		List<User> userByRole = userRepo.findByRole(role);
		return userByRole;
	}
	
	// Add User____________________________________________________________________________________
	public User addUser(User user) {
		return userRepo.save(user);
	}
	
	// Update User by specifier____________________________________________________________________
	// id
	public User updateUserById(User user, int id) {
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
	public User updateUserByEmail(String userEmail, UserUpdateDataDTO userUpdateDataDTO) {
	    // Retrieve the user from the database based on the provided email
		System.out.printf("user Email in patch:", userEmail);
	    User user = getUserByEmail(userEmail);

	    // Update the user's data with the provided fields
	    if (userUpdateDataDTO.getFirstName() != null) {
	        user.setFirstName(userUpdateDataDTO.getFirstName());
	    }
	    if (userUpdateDataDTO.getLastName() != null) {
	        user.setLastName(userUpdateDataDTO.getLastName());
	    }
	    //check new email:
	    String newEmail = userUpdateDataDTO.getEmail();
	    if (newEmail != null && newEmail.contains("@")) {
	        user.setEmail(newEmail);
	    } else {
	        throw new IllegalArgumentException("Invalid email format");
	    }

	    // Save the updated user entity
	    return userRepo.save(user);
	}
	
	// Update User Password:
	public void updateHasedPassword(User user, String newHashedPassword) {
	    // Set the new password for the user
	    user.setPassword(newHashedPassword);
	    
	    // Save the updated user entity with the new password
	    userRepo.save(user);
	}
	
	// Delete User by specifier____________________________________________________________________
	// id
	public void deleteUserById(int id) {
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
