package com.fdmgroup.CVGenerator.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fdmgroup.CVGenerator.service.UserService;

@RestController
@RequestMapping("api/v1/user")
@CrossOrigin(origins="http://localhost:3000")
public class UserController {
	
	@Autowired private UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	
	
	
	
	

}
