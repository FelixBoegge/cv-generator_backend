package com.fdmgroup.CVGenerator.DTO;

import com.fdmgroup.CVGenerator.model.ProfilePicture;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserInfoDTO {

	String firstName;
	String lastName;
	String email;
	String role;
	ProfilePicture profilePicture;
	
}
