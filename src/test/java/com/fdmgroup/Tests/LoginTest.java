package com.fdmgroup.Tests;

import org.junit.jupiter.api.Test;

import com.fdmgroup.CVGenerator.pages.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test
	void testLogin(){
		new LoginPage(driver).login("marcin@wp.pl", "Admin123");
		}
	
//	@Test
//	void generatingCV() {
//		new LoginPage(driver)
//		.logintwo("marcin@wp.pl", "Admin123")
//		.CreateCVtwo()
//		.completePersonalInformation("Germany", "Technical")
//		.fillExperiencetwo("tester", "DB", "Krakow", "05/2023", "02/2024", "JMeter")
//		.fillEducationtwo("math", "master", "UJ", "Krakow", "numbers", "01/2015" , "01/2018", "counting")
//		.fillTheSkilltwo("Selenium", "TestNG", "RestAssured", "ISTQB", "english", "B2", "history", "sport")
//		.generateCV();
//			}

}
