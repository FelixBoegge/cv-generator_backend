package com.fdmgroup.Tests;

import org.junit.jupiter.api.Test;

import com.fdmgroup.CVGenerator.pages.RegistrationPage;

public class RegistrationTest extends BaseTest {
	
	@Test
	void fullRegistration(){
		new RegistrationPage(driver).registerButton().register("marcin@wp.pl", "marcin", "jacoby", "Admin123", "Admin123");	
	}

}
