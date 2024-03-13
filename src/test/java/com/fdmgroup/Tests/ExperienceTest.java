package com.fdmgroup.Tests;

import org.junit.jupiter.api.Test;

import com.fdmgroup.CVGenerator.pages.EducationPage;
import com.fdmgroup.CVGenerator.pages.ExperiencePage;

public class ExperienceTest extends BaseTest{

	
	@Test
	public void experienceClearButton() {
		new ExperiencePage(driver).presseExperienceClearButton();
	}
	@Test
	public void pressExperienceSaveButton() {
		new ExperiencePage(driver).pressExperienceSaveButton();
	}
	@Test
	public void pressBackPersonalInformationeButton() {
		new ExperiencePage(driver).pressBackPersonalInfoButton();
	}
	@Test
	public void pressForwardEducationsButton() {
		new ExperiencePage(driver).pressForwardEducationButton();
	}
	@Test
	public void pressKeyModuleAddButton() {
		new ExperiencePage(driver).pressKeySkillAddButton();
	}
	@Test
	public void fillTheFields() {
		new ExperiencePage(driver).fillExperiencetwo("tester", "DB", "Krakow", "05/2023", "02/2024", "JMeter");
	}
}