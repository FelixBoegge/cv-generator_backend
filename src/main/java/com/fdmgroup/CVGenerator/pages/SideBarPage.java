package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SideBarPage extends BasePage {

	
	PersonalInformationPage personalInformationPage;
	ExperiencePage experiencePage;
	EducationPage educationPage;
	SkillsPage skillsPage;
	SummaryPage summaryPage;
	LoginPage loginPage;
	HomePage homePage;
	
	public SideBarPage(WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000");
	}
	
    @FindBy(id = "navsidebarHomepage")
    private WebElement homeLink;

    @FindBy(id = "navsidebarPersonalInfo")
    private WebElement personalInformationLink;

    @FindBy(id = "navsidebarExperience")
    private WebElement experienceLink;

    @FindBy(id = "navsidebarEducation")
    private WebElement educationLink;

    @FindBy(id = "navsidebarSkills")
    private WebElement skillsLink;

    @FindBy(id = "navsidebarSummary")
    private WebElement summaryLink;
    
  
    public PersonalInformationPage homeLink() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", homeLink);
        return personalInformationPage;
    }	
    public PersonalInformationPage personalInformationLink() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", personalInformationLink);
        return personalInformationPage;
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
    public SkillsPage skillsLink() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", skillsLink);
        return skillsPage;
    }
    public SummaryPage summaryLink() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", summaryLink);
        return summaryPage;
    }
    
    public HomePage sideBarCheck(WebElement sidebarpart) {
    		LoginPage loginPage = new LoginPage(driver);
    		loginPage.logintwo("marcin@wp.pl", "Admin123");
    		sidebarpart.click();
			return homePage;
    		
    	
	   	}
}



