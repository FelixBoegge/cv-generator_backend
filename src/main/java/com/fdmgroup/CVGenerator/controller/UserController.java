package com.fdmgroup.CVGenerator.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.DTO.UserInfoDTO;
import com.fdmgroup.CVGenerator.DTO.UserUpdateDataDTO;
import com.fdmgroup.CVGenerator.mapper.UserMapper;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.security.UserPrincipal;
import com.fdmgroup.CVGenerator.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/user")
@CrossOrigin(origins="http://localhost:3000")
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;
	private final UserMapper userMapper;
	private final PasswordEncoder passwordEncoder; 

	
	//_____________________________________________________________________________________________
	// Get all Users
	@GetMapping
	public ResponseEntity<List<UserInfoDTO>> getAllUsers() {
		List<UserInfoDTO> users = userService.getAllUsers().stream().map((user) -> userMapper.toDto(user)).toList();
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(users);
	}
	
	// Get user by token
	@GetMapping("/you")
	public ResponseEntity<UserInfoDTO> getYourUser(@AuthenticationPrincipal UserPrincipal principal) {
		User user = userService.getUserByEmail(principal.getUserEmail());
		UserInfoDTO userDto = userMapper.toDto(user);
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userDto);
	}
	
	
	// firstName/ lastName
	@GetMapping("/name/{firstName}{lastName}")
	public ResponseEntity<List<UserInfoDTO>> getUserByFirstNameAndLastName(
			@PathVariable String firstName, @PathVariable String lastName) {
		List<UserInfoDTO> userByFullName = userService.getUserByFistNameAndLastName(firstName, lastName).stream().map((user) -> userMapper.toDto(user)).toList();
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userByFullName);	
	}
	
	//_____________________________________________________________________________________________
	@PostMapping("/register")
	public ResponseEntity<Void> addUser(@Valid @RequestBody User user) {
        user.setRole("ROLE_CONSULTANT");
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);
		userService.addUser(user);
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.build();
	}
	
	//_____________________________________________________________________________________________
	// update user
	@PatchMapping("/you")
	public ResponseEntity<Void> updateYourUser(@AuthenticationPrincipal UserPrincipal principal, 
			@RequestBody UserUpdateDataDTO userUpdateDataDTO) {
		User user = userService.updateUserByEmail(principal.getUserEmail(), userUpdateDataDTO);
		UserInfoDTO userDto = userMapper.toDto(user);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
	// DELETE user by token________________________________________________________________________
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteUserById(@PathVariable int id) {
		userService.deleteUserById(id);
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
}
