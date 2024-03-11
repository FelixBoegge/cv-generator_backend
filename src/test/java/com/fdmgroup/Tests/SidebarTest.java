package com.fdmgroup.Tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.fdmgroup.CVGenerator.pages.LoginPage;
import com.fdmgroup.CVGenerator.pages.SideBarPage;
import com.fdmgroup.CVGenerator.pages.SummaryPage;

public class SidebarTest extends BaseTest {


	@Test
	public void homeLink() {
	new SideBarPage(driver).homeLink();
	}
	@Test
	public void personalInfoLink() {
		new SideBarPage(driver).personalInformationLink();
	}
	@Test
	public void experienceLink() {
		new SideBarPage(driver).experienceLink();
	}
	@Test
	public void educationLink() {
		new SideBarPage(driver).educationLink();
	}
	@Test
	public void skillsLink() {;
		new SideBarPage(driver).skillsLink();
	}
	@Test
	public void summaryLink() {
		new SideBarPage(driver).summaryLink();
	}

	
}
