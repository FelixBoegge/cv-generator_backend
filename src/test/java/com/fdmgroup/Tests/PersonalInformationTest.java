package com.fdmgroup.Tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;

import com.fdmgroup.CVGenerator.pages.PersonalInformationPage;

public class PersonalInformationTest extends BaseTest{
	
	@Test
	void locationInput() {
		new PersonalInformationPage(driver).locationInput();
	}
	@Test
	void streamInput() {
		new PersonalInformationPage(driver).streamInput();
	}
	@Test
	void backHomepageButton() {
		new PersonalInformationPage(driver).backHomepageButton();
	}
	@Test
	void forwardExperienceButton() {
		new PersonalInformationPage(driver).forwardExperienceButton();
	}
	@Test
	void personalDataClearButton() {
		new PersonalInformationPage(driver).personalDataClearButton();
	}
	@Test
	void personalDataSaveButton() {
		new PersonalInformationPage(driver).personalDataSaveButton();
	}
	@Test
	void completepersonalInfo() {
		new PersonalInformationPage(driver).completePersonalInformation("Germany", "Technical");
	}
	
}
