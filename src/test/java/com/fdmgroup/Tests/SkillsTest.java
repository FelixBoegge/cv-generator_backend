package com.fdmgroup.Tests;

import org.junit.jupiter.api.Test;

import com.fdmgroup.CVGenerator.pages.SkillsPage;

public class SkillsTest extends BaseTest{
	
	
	@Test
	public void pressCompetenceNameAddButton() {
		new SkillsPage(driver).pressCompetenceNameAddButton();
	}
	@Test
	public void pressCertificateAddButton() {
		new SkillsPage(driver).pressCertificateAddButton();
	}
	@Test
	public void pressLanguageAddButton() {
		new SkillsPage(driver).pressLanguageAddButton();
	}
	@Test
	public void pressInterestNameAddButton() {
		new SkillsPage(driver).pressInterestNameAddButton();
	}
	@Test
	public void pressbackEducationButton() {
		new SkillsPage(driver).pressbackEducationButton();
	}
	@Test
	public void pressforwardSummaryButton() {
		new SkillsPage(driver).pressforwardSummaryButton();
	}
	@Test
	public void fillTheSkill() {
		new SkillsPage(driver).fillTheSkill(null, null, null, null, null);
	}

}
