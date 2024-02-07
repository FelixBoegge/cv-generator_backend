package com.fdmgroup.CVGenerator;

import java.util.ArrayList;
import java.util.Properties;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Bean;

import com.fdmgroup.CVGenerator.model.User;
import com.fdmgroup.CVGenerator.model.UserRole;
import com.fdmgroup.CVGenerator.service.UserRoleService;
import com.fdmgroup.CVGenerator.service.UserService;

@SpringBootApplication
public class CvGeneratorBackendNewApplication {

	public static void main(String[] args) {
		SpringApplication application = new SpringApplication(CvGeneratorBackendNewApplication.class);
//		TokenGenerator tokengen = new TokenGenerator();
//		
//		String token = tokengen.getToken("C:\\Users\\felix\\Documents\\FDM\\CV_Generator\\cv-generator-backend-new\\MySQL-Course-Login.ps1");
//		Properties properties = new Properties();
//        properties.setProperty("spring.datasource.url", "jdbc:mysql://fdmt-mysql-uks-mysqlcourse-001.mysql.database.azure.com:3306/cv_generator_pod");
//        properties.setProperty("spring.datasource.username", "Felix.Boegge@fdmgroup.com");
//        properties.setProperty("spring.datasource.password", token);
//        properties.setProperty("spring.datasource.driver-class-name", "com.mysql.cj.jdbc.Driver");
//
//        application.setDefaultProperties(properties);
		application.run(args);		
	}
	
	
//	@Bean
//    ApplicationListener<ApplicationReadyEvent> applicationReadyListener(UserRoleService userRoleService, UserService userService) {
//        return event -> {
//        	UserRole admin = userRoleService.addUserRole(new UserRole("Admin"));
//        	UserRole consultant = userRoleService.addUserRole(new UserRole("Consultant"));
//            userService.addUser(new User("Jack", "Reacher", "jack.reacher@gmail.com", "password", consultant));
//            userService.addUser(new User("John", "Wick", "john.wick@web.de", "123456789", admin));
//
//            ArrayList<User> users = (ArrayList<User>) userService.getAllUser();
//            for (User user : users) {
//                System.out.println(user);
//            }
//        };
//    }

}
