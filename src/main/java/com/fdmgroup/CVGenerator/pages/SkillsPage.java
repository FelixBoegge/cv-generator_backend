package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SkillsPage extends BasePage {

	public SkillsPage (WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000/skills");
	}
	
		SummaryPage summaryPage;
		EducationPage educationPage;
	
	    @FindBy(id = "competenceName")
	    private WebElement competenceName;

	    @FindBy(id = "competenceNameAddButton")
	    private WebElement competenceNameAddButton;

	    @FindBy(id = "certificate")
	    private WebElement certificate;

	    @FindBy(id = "certificateAddButton")
	    private WebElement certificateAddButton;

	    @FindBy(id = "languageType")
	    private WebElement languageType;

	    @FindBy(id = "languageAddButton")
	    private WebElement languageAddButton;

	    @FindBy(id = "languageLevel")
	    private WebElement languageLevel;

	    @FindBy(id = "interestName")
	    private WebElement interestName;

	    @FindBy(id = "interestNameAddButton")
	    private WebElement interestNameAddButton;

	    @FindBy(id = "backEducationButton")
	    private WebElement backEducationButton;

	    @FindBy(id = "forwardSummaryButton")
	    private WebElement forwardSummaryButton;
		
	    
	    public SkillsPage pressCompetenceNameAddButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", competenceNameAddButton);
	        return this;
	    }	 
	    public SkillsPage pressCertificateAddButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", certificateAddButton);
	        return this;  
	    }	
	    public SkillsPage pressLanguageAddButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", languageAddButton);
	        return this;  
	    }	
	    public SkillsPage pressInterestNameAddButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", interestNameAddButton);
	        return this;  
	    }	
	    public EducationPage pressbackEducationButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", backEducationButton);
	        return educationPage;  
	    }
	    public SummaryPage pressforwardSummaryButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", forwardSummaryButton);
	        return summaryPage;  
	    }
	    public void fillTheSkill(String competence, String certificateName, String language, String Level, String interest) {
	    	type(competenceName, competence);
	    	pressCompetenceNameAddButton();
	    	type(certificate, certificateName);
	    	pressCertificateAddButton();
	    	type(languageType, language);
	    	type(languageLevel, Level);
	    	pressLanguageAddButton();
	    	type(interestName, interest);
	    	pressInterestNameAddButton();
	    }
	    public SummaryPage fillTheSkilltwo(String competence,String competence2, String competence3, String certificateName, String language, String Level, String interest, String interest2) {
	    	type(competenceName, competence);
	    	pressCompetenceNameAddButton();
	    	type(competenceName, competence2);
	    	pressCompetenceNameAddButton();
	    	type(competenceName, competence3);
	    	pressCompetenceNameAddButton();
	    	type(certificate, certificateName);
	    	pressCertificateAddButton();
	    	type(languageType, language);
	    	dropdown(languageLevel, Level);
	    	pressLanguageAddButton();
	    	type(interestName, interest);
	    	pressInterestNameAddButton();
	    	type(interestName, interest2);
	    	pressInterestNameAddButton();
	    	pressforwardSummaryButton();
	    	return new SummaryPage(driver);
	    }
}
