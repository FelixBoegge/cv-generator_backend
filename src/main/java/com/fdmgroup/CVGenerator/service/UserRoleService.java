package com.fdmgroup.CVGenerator.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fdmgroup.CVGenerator.exception.ResourceNotFoundException;
import com.fdmgroup.CVGenerator.model.UserRole;
import com.fdmgroup.CVGenerator.repository.UserRoleRepository;

@Service
public class UserRoleService {
	
	private final UserRoleRepository userRoleRepo;

	public UserRoleService(UserRoleRepository userRoleRepo) {
		this.userRoleRepo = userRoleRepo;
	}
	
	// Get all User roles__________________________________________________________________________
	public List<UserRole> getAllUserRoles() {
		return userRoleRepo.findAll();
	}
	
	// Get User role(s) by specifier_______________________________________________________________
	// id
	public UserRole getUserRoleById(int id) {
		Optional<UserRole> optUserRoleIdGet = userRoleRepo.findById(id);
		if (optUserRoleIdGet.isEmpty()) {
			throw new ResourceNotFoundException("User role with id: " + id + " not found!");
		}
		return optUserRoleIdGet.get();
	}
	
	// roleName
	public UserRole getUserRoleByName(String roleName) {
		Optional<UserRole> optUserRoleNameGet = userRoleRepo.findByRoleName(roleName);
		if (optUserRoleNameGet.isEmpty()) {
			throw new ResourceNotFoundException("User role with name: " + roleName + " not found!");
		}
		return optUserRoleNameGet.get();
	}
	
	// Add User role_______________________________________________________________________________
	public UserRole addUserRole(UserRole userRole) {
		return userRoleRepo.save(userRole);
	}
	
	// Update User role by roleName________________________________________________________________
	public UserRole updateUserRoleByName(UserRole role, String roleName) {
		Optional<UserRole> optUserRoleNameUpdate = userRoleRepo.findByRoleName(roleName);
		if (optUserRoleNameUpdate.isEmpty()) {
			throw new ResourceNotFoundException("User role with name: " + roleName + " not found!");
		}
		role.setId(optUserRoleNameUpdate.get().getId());
		return userRoleRepo.save(role);
	}
	
	// Delete User role by name____________________________________________________________________
	public void deleteUserRoleByName(String roleName) {
		Optional<UserRole> optUserRoleNameDelete = userRoleRepo.findByRoleName(roleName);
		if (optUserRoleNameDelete.isEmpty()) {
			throw new ResourceNotFoundException("User role with name '" + roleName + "' not found");
		}
		userRoleRepo.deleteByRoleName(roleName);
	}
	
}
