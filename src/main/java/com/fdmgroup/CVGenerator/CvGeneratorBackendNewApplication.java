package com.fdmgroup.CVGenerator;

import java.util.ArrayList;
import java.util.Properties;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;

import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.service.UserService;


@SpringBootApplication
public class CvGeneratorBackendNewApplication {

	public static void main(String[] args) {
		SpringApplication application = new SpringApplication(CvGeneratorBackendNewApplication.class);
//		DatabaseCredentials credentials = new DatabaseCredentials();
//		TokenGenerator tokengen = new TokenGenerator();
//		
//		String token = tokengen.getToken(credentials.getTokenScriptPath());
//		Properties properties = new Properties();
//        properties.setProperty("spring.datasource.url", credentials.getDatabaseUrl());
//        properties.setProperty("spring.datasource.username", credentials.getUsername());
//        properties.setProperty("spring.datasource.password", token);
//        properties.setProperty("spring.datasource.driver-class-name", "com.mysql.cj.jdbc.Driver");
//
//        application.setDefaultProperties(properties);
		application.run(args);		
	}
	
	
	@Bean
    ApplicationListener<ApplicationReadyEvent> applicationReadyListener(UserService userService) {
        return event -> {
        	ArrayList<User> users = (ArrayList<User>) userService.getAllUser();
            for (User user : users) {
                System.out.println(user);
            }
//        	Boolean listenerExecuted = false;
//        	if (!listenerExecuted) {	
//	            userService.addUser(new User(
//	            		"Jack",
//	            		"Reacher",
//	            		"jack.reacher@gmail.com",
//	            		"$2a$12$QDYVMFsYWkbwDnqITuEkvOxs5qAkRmErh/Zj3dVWnB6XMEynAV6Te",
//	            		"ROLE_ADMIN"));
//	            
//	            userService.addUser(new User(
//	            		"John",
//	            		"Wick",
//	            		"john.wick@web.de",
//	            		"$2a$12$QDYVMFsYWkbwDnqITuEkvOxs5qAkRmErh/Zj3dVWnB6XMEynAV6Te",
//	            		"ROLE_CONSULTANT"));
//	            
//	            listenerExecuted = true;
//        	}
        };
    }

}
