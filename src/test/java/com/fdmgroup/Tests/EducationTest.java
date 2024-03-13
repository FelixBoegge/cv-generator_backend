package com.fdmgroup.Tests;

import org.junit.jupiter.api.Test;
import com.fdmgroup.CVGenerator.pages.EducationPage;

public class EducationTest extends BaseTest {

	
	@Test
	public void educationClearButton() {
		new EducationPage(driver).presseEducationClearButton();
	}
	@Test
	public void pressEducationSaveButton() {
		new EducationPage(driver).pressEducationSaveButton();
	}
	@Test
	public void pressBackExperienceButton() {
		new EducationPage(driver).pressBackExperienceButton();
	}
	@Test
	public void pressForwardSkillsButton() {
		new EducationPage(driver).pressForwardSkillsButton();
	}
	@Test
	public void pressKeyModuleAddButton() {
		new EducationPage(driver).pressKeyModuleAddButton();
	}
	@Test
	public void fillTheFields() {
		new EducationPage(driver).fillEducation();
	}
	
}
