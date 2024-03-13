package com.fdmgroup.Tests;

import org.junit.jupiter.api.Test;

import com.fdmgroup.CVGenerator.pages.UsersPage;

public class UsersTest extends BaseTest {
	
	@Test
	void searchButton(){
		new UsersPage(driver).userPageEnter().searchButton();
	}
	@Test
	void showAllUsers(){
		new UsersPage(driver).userPageEnter().searchButton();
	}
	@Test
	void search(){
		new UsersPage(driver).userPageEnter().fillFields("michau", "bialek");
	}
}
