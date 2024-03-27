package com.fdmgroup.CVGenerator.controller;

import java.util.Arrays;
import java.util.List;

import com.fdmgroup.CVGenerator.DTO.UserResetPasswordDTO;
import com.fdmgroup.CVGenerator.model.enums.SecretQuestions;
import com.fdmgroup.CVGenerator.security.EnumEncoder;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.fdmgroup.CVGenerator.DTO.UserInfoDTO;
import com.fdmgroup.CVGenerator.DTO.UserUpdateDataDTO;
import com.fdmgroup.CVGenerator.DTO.UserUpdatePasswordDTO;
import com.fdmgroup.CVGenerator.exception.InvalidOldPasswordException;
import com.fdmgroup.CVGenerator.exception.PasswordMismatchException;
import com.fdmgroup.CVGenerator.mapper.UserMapper;
import com.fdmgroup.CVGenerator.model.ProfilePicture;
import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.security.UserPrincipal;
import com.fdmgroup.CVGenerator.service.ProfilePictureService;
import com.fdmgroup.CVGenerator.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/user")
@CrossOrigin(origins = "http://localhost:3000")
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;
	private final ProfilePictureService profilePictureService;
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
	
	// Get user by firstName/ lastName
	@GetMapping("/name/{firstName}{lastName}")
	public ResponseEntity<List<UserInfoDTO>> getUserByFirstNameAndLastName(
			@PathVariable String firstName, @PathVariable String lastName) {
		List<UserInfoDTO> userByFullName = userService.getUserByFistNameAndLastName(firstName, lastName).stream().map((user) -> userMapper.toDto(user)).toList();
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userByFullName);	
	}
	
	//_____________________________________________________________________________________________
	// Update user-data except password and profilePicture
	@PatchMapping("/you")
	public ResponseEntity<UserInfoDTO> updateYourUser(@AuthenticationPrincipal UserPrincipal principal, 
	        @RequestBody UserUpdateDataDTO userUpdateDataDTO) {
	    User user = userService.updateUserByEmail(principal.getUserEmail(), userUpdateDataDTO);
		UserInfoDTO userDto = userMapper.toDto(user);
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(userDto);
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
        System.out.println(oldPassword);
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
    
    // update user profilePicture
    @PostMapping(value = "/you/profile-picture", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Void> uploadProfilePicture(
    		@AuthenticationPrincipal UserPrincipal principal,
    		@RequestBody ProfilePicture profilePicture) {
    	
    	if (profilePicture == null || profilePicture.getBase64() == null || profilePicture.getBase64().length == 0) {
    		return ResponseEntity
   				 .status(HttpStatus.NO_CONTENT)
   				 .build();
   	 	}
    	
    	User userToAddPictureTo = userService.getUserByEmail(principal.getUserEmail());
    	
//    	if (userToAddPictureTo.getProfilePicture() != null) {
//    		profilePictureService.deleteProfilePictureById(userToAddPictureTo.getProfilePicture().getId());
//    	}
    	
    	    	
    	System.out.println(userToAddPictureTo);
    	System.out.println(profilePicture);
    	System.out.println(profilePicture.getBase64());
    	userToAddPictureTo.setProfilePicture(profilePicture);
    	
    	return ResponseEntity
    			.status(HttpStatus.OK)
    			.build();
    }
    
	
	//_____________________________________________________________________________________________
	@PostMapping("/register")
	public ResponseEntity<Void> addUser(@Valid @RequestBody User user) {
        user.setRole("ROLE_CONSULTANT");
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        System.out.println(user.getSecurityAnswer());
        String hashedAnswer = passwordEncoder.encode(user.getSecurityAnswer());
        user.setPassword(hashedPassword);

        user.setSecurityAnswer(hashedAnswer);
        userService.addUser(user);
        return ResponseEntity
                .status(HttpStatus.CREATED)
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

    @GetMapping("/questionsId")
    public ResponseEntity<List<SecretQuestions>> getAllQuestionsId() {
        List<SecretQuestions> questions = Arrays.stream(SecretQuestions.values()).toList();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(questions);
    }

    @GetMapping("/questions")
    public ResponseEntity<List<String>> getAllQuestions() {
        List<String> questions = Arrays.stream(SecretQuestions.values()).map(x->x.getQuestion()).toList();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(questions);
    }

    @GetMapping("/questions/get")
    public ResponseEntity<String> getQuestionById(@RequestParam(name = "SecretQuestion", required = false) SecretQuestions sQ) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(sQ.getQuestion());
    }

    /**
     * Endpoint to reset password via secret question/answer.
     *
     * @param principal
     * @param userResetPasswordDTO
     */
    @PatchMapping("/you/resetPassword")
    public void resetYourPassword(@AuthenticationPrincipal UserPrincipal principal,
                                  @RequestBody UserResetPasswordDTO userResetPasswordDTO) {
        String userEmail = principal.getUserEmail();
        User user = userService.getUserByEmail(userEmail);

        //System.out.println(userResetPasswordDTO.getSecretQuestion().getQuestion());

        //compare stored secret answer and question in DB with given oldPassword
        String secretAnswer = user.getSecurityAnswer();
        String secretAnswerTransmitted = userResetPasswordDTO.getSecretAnswer();
        System.out.println(secretAnswerTransmitted);
        if (!passwordEncoder.matches(secretAnswerTransmitted, secretAnswer)
                /*|| !userResetPasswordDTO.getSecretQuestion().getQuestion().equals(user.getSecurityQuestion().getQuestion())*/) {
            throw new InvalidOldPasswordException("Secret answer does not match secret question");
        }

        //Compare the newPassword to confirmNewPassword
        String newPassword = userResetPasswordDTO.getNewPassword();
        String confirmNewPassword = userResetPasswordDTO.getConfirmNewPassword();
        if (!newPassword.equals(confirmNewPassword)) {
            throw new PasswordMismatchException("New password and confirm new password do not match");
        }

        // If all validations pass, update the password in the database
        String newHashedPassword = passwordEncoder.encode(newPassword);
        userService.updateHasedPassword(user, newHashedPassword);
    }

    @GetMapping("/securityQuestion")
    public ResponseEntity<SecretQuestions> getSecurityQuestion(@RequestParam String email) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(userService
                        .getUserByEmail(email)
                        .getSecurityQuestion());
    }
}
