package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SummaryPage extends BasePage {

	public SummaryPage(WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000/summary");
	}
	
	PersonalInformationPage personalInfomationPage;
	EducationPage educationPage;
	ExperiencePage experiencePage;
	SkillsPage skillsPage;
	
		
	    @FindBy(id = "personalInfoLink")
	    private WebElement personalInfoLink;

	    @FindBy(id = "experienceLink")
	    private WebElement experienceLink;

	    @FindBy(id = "educationLink")
	    private WebElement educationLink;

	    @FindBy(id = "skillsCompetencesLink")
	    private WebElement skillsCompetencesLink;

	    @FindBy(id = "skillsCertificatesLink")
	    private WebElement skillsCertificatesLink;

	    @FindBy(id = "skillsLanguagesLink")
	    private WebElement skillsLanguagesLink;

	    @FindBy(id = "skillsInterestsLink")
	    private WebElement skillsInterestsLink;

	    @FindBy(id = "save-cv-button")
	    private WebElement saveCVButton;

	    @FindBy(id = "generate-cv-button")
	    private WebElement generateCVButton;

	    @FindBy(id = "generateWord")
	    private WebElement generateWordButton;

	    @FindBy(id = "generatePDF")
	    private WebElement generatePDFButton;
		
		
	    public PersonalInformationPage personalInfoLink() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", personalInfoLink);
	        return personalInfomationPage;
	    }	
	    public ExperiencePage experienceLink() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", experienceLink);
	        return experiencePage;
	    }	
	    public EducationPage educationLink() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", educationLink);
	        return educationPage;
	    }	
	    public SkillsPage skillsCompetencesLink() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", skillsCompetencesLink);
	        return skillsPage;
	    }	
	    public SkillsPage skillsCertificatesLink() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", skillsCertificatesLink);
	        return skillsPage;
	    }	
	    public SkillsPage skillsLanguagesLink() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", skillsLanguagesLink);
	        return skillsPage;
	    }	
	    public SkillsPage skillsInterestsLink() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", skillsInterestsLink);
	        return skillsPage;
	    }
	    public SummaryPage saveCVButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", saveCVButton);
	        return this;
	    }
	    public SummaryPage generateCVButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", generateCVButton);
	        return this;
	    }
	    public SummaryPage generateWordButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", generateWordButton);
	        return this;
	    }
	    public SummaryPage generatePDFButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", generatePDFButton);
	        return this;
	    }
	    
	    public void generateCV() {
	    	generateCVButton();
	    	generatePDFButton();
	    }
	}


