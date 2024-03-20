package com.fdmgroup.CVGenerator.controller;

import java.net.URI;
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
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.fdmgroup.CVGenerator.DTO.UserInfoDTO;
import com.fdmgroup.CVGenerator.DTO.UserUpdateDataDTO;
import com.fdmgroup.CVGenerator.DTO.UserUpdatePasswordDTO;
import com.fdmgroup.CVGenerator.exception.InvalidOldPasswordException;
import com.fdmgroup.CVGenerator.exception.PasswordMismatchException;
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
	@GetMapping
	public ResponseEntity<List<UserInfoDTO>> getAllUsers() {
		List<UserInfoDTO> users = userService.getAllUsers().stream().map((user) -> userMapper.toDto(user)).toList();
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(users);
	}
	
	// GET mappings by specifier (id, firstName/lastName, role, email)_____________________________
	// id
	@GetMapping("/{id}")
	public ResponseEntity<User> getUserById(@PathVariable int id) {
		User userById = userService.getUserById(id);
		if (userById != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(userById);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}
	
	@GetMapping("/you")
	public ResponseEntity<UserInfoDTO> getYourUser(@AuthenticationPrincipal UserPrincipal principal) {
		User user = userService.getUserByEmail(principal.getUserEmail());
		UserInfoDTO userDto = userMapper.toDto(user);
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userDto);
	}
	
	@PatchMapping("/you")
	public void updateYourUser(@AuthenticationPrincipal UserPrincipal principal, 
			@RequestBody UserUpdateDataDTO userUpdateDataDTO) {
		User user = userService.updateUserByEmail(principal.getUserEmail(), userUpdateDataDTO);

	}
	
	 // This method updates the password of the currently logged-in user
    @PatchMapping("/you/PasswordChange")
    public void updateYourPassword(@AuthenticationPrincipal UserPrincipal principal, 
                                   @RequestBody UserUpdatePasswordDTO userUpdatePasswordDTO) {
        String userEmail = principal.getUserEmail();
        User user = userService.getUserByEmail(userEmail);
        
        //compare stored Password in DB with given oldPassword
        String hashedPasswordFromDatabase = user.getPassword();
        String oldPassword = userUpdatePasswordDTO.getOldPassword();
        if (!passwordEncoder.matches(oldPassword, hashedPasswordFromDatabase)) {
            throw new InvalidOldPasswordException("Old password is incorrect");
        }
        if (!passwordEncoder.matches(oldPassword, hashedPasswordFromDatabase)) {
            throw new InvalidOldPasswordException("Old password is incorrect");
        }
        
        //Compare the newPassword to confirmNewPassword
        String newPassword = userUpdatePasswordDTO.getNewPassword();
        String confirmNewPassword = userUpdatePasswordDTO.getConfirmNewPassword();
        if (!newPassword.equals(confirmNewPassword)) {
            throw new PasswordMismatchException("New password and confirm new password do not match");
        }
        
        // If all validations pass, update the password in the database
        String newHashedPassword = passwordEncoder.encode(newPassword);
        userService.updateHasedPassword(user, newHashedPassword);
    }

	
	// firstName/ lastName
	@GetMapping("/name/{firstName}{lastName}")
	public ResponseEntity<List<User>> getUserByFirstNameAndLastName(
			@PathVariable String firstName, @PathVariable String lastName) {
		List<User> userByFullName = userService.getUserByFistNameAndLastName(firstName, lastName);
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userByFullName);	
	}
	
	// role
	@GetMapping("/role/{role}")
	public ResponseEntity<List<User>> getUserByRole(@PathVariable String role) {
		List<User> userByRole = userService.getUserByRole(role);
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userByRole);	
	}
	
	// email
	@GetMapping("/email/{email}")
	public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
		User userByEmail = userService.getUserByEmail(email);
		if (userByEmail != null) {
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(userByEmail);
		}
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.build();
	}
	
	//_____________________________________________________________________________________________
	@PostMapping("/register")
	public ResponseEntity<User> addUser(@Valid @RequestBody User user) {
        user.setRole("ROLE_CONSULTANT");
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);
		User createdUser = userService.addUser(user);
		URI location = ServletUriComponentsBuilder
				.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(createdUser.getId())
				.toUri();
		return ResponseEntity
				.created(location)
				.body(createdUser);
	}
	
	// PUT mappings by specifier (id, email)_______________________________________________________
	// id
	@PutMapping("/{id}")
	public ResponseEntity<User> updateUserById(
			@Valid @RequestBody User user, @PathVariable int id) {
		return ResponseEntity
				.ok(userService.updateUserById(user, id));
	}
	
	// email
	@PutMapping("/email/{email}")
	public ResponseEntity<User> updateUserByEmail(
			@Valid @RequestBody User user, @PathVariable String email) {
		return ResponseEntity
				.ok(userService.updateUserByEmail(user, email));
	}
	
	// DELETE user by token________________________________________________________________________
	@DeleteMapping()
	public ResponseEntity<Void> deleteUserByToken(
			@AuthenticationPrincipal UserPrincipal principal) {
		userService.deleteUserByEmail(principal.getUserEmail());
		return ResponseEntity
				.status(HttpStatus.OK)
				.build();
	}
	
}
