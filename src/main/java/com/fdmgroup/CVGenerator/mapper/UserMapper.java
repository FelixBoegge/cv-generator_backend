package com.fdmgroup.CVGenerator.mapper;

import org.springframework.stereotype.Component;

import com.fdmgroup.CVGenerator.DTO.UserInfoDTO;
import com.fdmgroup.CVGenerator.model.User;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserMapper {
	
	public UserInfoDTO toDto(User user) {
		UserInfoDTO dto = new UserInfoDTO();
		
		dto.setFirstName(user.getFirstName());
		dto.setLastName(user.getLastName());
		dto.setEmail(user.getEmail());
		dto.setRole(user.getRole().split("_")[1].toLowerCase());
		dto.setProfilePicture(user.getProfilePicture());
		
		return dto;
	}

}
