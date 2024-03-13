package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ExperiencePage extends BasePage{

	public ExperiencePage(WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000/experience");
	}
	
	PersonalInformationPage personalInformationPage;
	EducationPage educationPage;
	
	@FindBy(id = "jobTitle")
    private WebElement jobTitle;

    @FindBy(id = "companyName")
    private WebElement companyName;

    @FindBy(id = "companyPlace")
    private WebElement companyPlace;

    @FindBy(id = "startDate")
    private WebElement startDate;

    @FindBy(id = "endDate")
    private WebElement endDate;

    @FindBy(id = "ongoing")
    private WebElement ongoing;

    @FindBy(id = "keySkill")
    private WebElement keySkill;

    @FindBy(id = "keySkillAddButton")
    private WebElement keySkillAddButton;

    @FindBy(id = "experienceSaveButton")
    private WebElement experienceSaveButton;

    @FindBy(id = "backPersonalInfoButton")
    private WebElement backPersonalInfoButton;

    @FindBy(id = "forwardEducationButton")
    private WebElement forwardEducationButton;

    @FindBy(id = "experienceClearButton")
    private WebElement experienceClearButton;

    
    public ExperiencePage presseExperienceClearButton() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", experienceClearButton);
        return this;
    }
    public ExperiencePage pressExperienceSaveButton() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", experienceSaveButton);
        return this;
    }
    public PersonalInformationPage pressBackPersonalInfoButton() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", backPersonalInfoButton);
        return personalInformationPage;
    }
    public EducationPage pressForwardEducationButton() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", forwardEducationButton);
        return educationPage;
    }
    public ExperiencePage pressKeySkillAddButton() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", keySkillAddButton);
        return this;
    }

    public void fillExperience() {
    type(jobTitle, "Singer");
    type(companyName, "Polsat");
    type(companyPlace, "Warszawa");
    type(startDate, "11/2018");
    type(endDate, "12/2020");
    type(keySkill, "voice");
    pressKeySkillAddButton();
    pressExperienceSaveButton();
    }
    
    public EducationPage fillExperiencetwo(String job, String company, String place, String dateStart, String dateEnd, String skill) {
    type(jobTitle, job);
    type(companyName, company);
    type(companyPlace, place);
    type(startDate, dateStart);
    type(endDate, dateEnd);
    type(keySkill, skill);
    pressKeySkillAddButton();
    pressExperienceSaveButton();
    pressForwardEducationButton();
    return new EducationPage(driver);
    }
    

}


