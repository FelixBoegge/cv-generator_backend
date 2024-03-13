package com.fdmgroup.Tests;

import org.junit.jupiter.api.Test;

import com.fdmgroup.CVGenerator.pages.HomePage;

public class HomeTest extends BaseTest {

	@Test
	public void login() {
		new HomePage(driver).login();
	}
	@Test
	public void register() {
		new HomePage(driver).register();
	}
	@Test
	public void userDashboard() {
		new HomePage(driver).userDashboard();
	}
	@Test
	public void fdmCvGeneratorLogo() {
		new HomePage(driver).fdmCvGenerator();
	}
	@Test
	public void account() {
		new HomePage(driver).account();
	}
	@Test
	public void loginAfterAccount() {
		new HomePage(driver).loginAfterAccount();
	}
	@Test
	public void registerAfterAccount() {
		new HomePage(driver).registerAfterAccount();
	}
	@Test
	public void clickCV() {
		new HomePage(driver).CreateCV();
	}
}
