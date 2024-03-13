package com.fdmgroup.Tests;

import org.junit.jupiter.api.Test;

import com.fdmgroup.CVGenerator.pages.SummaryPage;

public class SummaryTest extends BaseTest {

	
	@Test
	public void personalInfoLink() {
		new SummaryPage(driver).personalInfoLink();
	}
	@Test
	public void experienceLink() {
		new SummaryPage(driver).experienceLink();
	}
	@Test
	public void educationLink() {
		new SummaryPage(driver).educationLink();
	}
	@Test
	public void skillsCompetencesLink() {
		new SummaryPage(driver).skillsCompetencesLink();
	}
	@Test
	public void skillsCertificatesLink() {
		new SummaryPage(driver).skillsCertificatesLink();
	}
	@Test
	public void skillsLanguagesLink() {
		new SummaryPage(driver).skillsLanguagesLink();
	}
	@Test
	public void skillsInterestsLink() {
		new SummaryPage(driver).skillsInterestsLink();
	}
	@Test
	public void saveCVButton() {
		new SummaryPage(driver).saveCVButton();
	}
	@Test
	public void generateCVButton() {
		new SummaryPage(driver).generateCVButton();
	}
	@Test
	public void generateWordButton() {
		new SummaryPage(driver)
		.generateCVButton()
		.generateWordButton();
	}
	@Test
	public void generatePDFButton() {
		new SummaryPage(driver)
		.generateCVButton()
		.generatePDFButton();
	}

	
}
