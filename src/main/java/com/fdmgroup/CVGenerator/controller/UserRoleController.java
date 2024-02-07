package com.fdmgroup.CVGenerator.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fdmgroup.CVGenerator.model.UserRole;
import com.fdmgroup.CVGenerator.service.UserRoleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/user-role")
@CrossOrigin(origins="http://localhost:3000")
public class UserRoleController {
	
	@Autowired private final UserRoleService userRoleService;

	public UserRoleController(UserRoleService userRoleService) {
		this.userRoleService = userRoleService;
	}
	
	//_____________________________________________________________________________________________
	@GetMapping
	public ResponseEntity<List<UserRole>> getAllUserRoles() {
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userRoleService.getAllUserRoles());
	}
	
	// GET mappings by specifier (id, roleName)____________________________________________________
	// id
	@GetMapping("/{id}")
	public ResponseEntity<UserRole> getUserRoleById(@PathVariable int id) {
		UserRole userRoleById = userRoleService.getUserRoleById(id);
		if (userRoleById != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(userRoleById);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}
	
	// roleName
	@GetMapping("/name/{roleName}")
	public ResponseEntity<UserRole> getUserRoleByName(@PathVariable String roleName) {
		UserRole userRoleByName = userRoleService.getUserRoleByName(roleName);
		if (userRoleByName != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(userRoleByName);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}
	
	//_____________________________________________________________________________________________
	@PostMapping
	public ResponseEntity<UserRole> addUserRole(@Valid @RequestBody UserRole userRole) {
		UserRole createdUserRole = userRoleService.addUserRole(userRole);
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(createdUserRole.getId())
				.toUri();
		return ResponseEntity
				.created(location)
				.body(createdUserRole);
	}
	
	// PUT mapping by roleName_____________________________________________________________________
	@PutMapping("/name/{roleName}")
	public ResponseEntity<UserRole> updateUserRoleByName(
			@Valid @RequestBody UserRole userRole, @PathVariable String roleName) {
		return ResponseEntity
				.ok(userRoleService.updateUserRoleByName(userRole, roleName));
	}
	
	// DELETE mapping by roleName__________________________________________________________________
	@DeleteMapping("/name/{roleName}")
	public ResponseEntity<Void> deleteUserRoleByName(@PathVariable String roleName) {
		userRoleService.deleteUserRoleByName(roleName);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
}
