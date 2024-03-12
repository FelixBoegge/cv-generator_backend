package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class PersonalInformationPage extends BasePage {

	public PersonalInformationPage(WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000/personal-info");
	}
		 // Personal Information Elements
	    @FindBy(id = "location")
	    private WebElement locationInput;

	    @FindBy(id = "stream")
	    private WebElement streamInput;

	    @FindBy(id = "backHomepageButton")
	    private WebElement backHomepageButton;

	    @FindBy(id = "forwardExperienceButton")
	    private WebElement forwardExperienceButton;

	    @FindBy(id = "personalDataClearButton")
	    private WebElement personalDataClearButton;

	    @FindBy(id = "personalDataSaveButton")
	    private WebElement personalDataSaveButton;
		
	    @FindBy(id = "location")
	    private WebElement location;
	    
	    @FindBy(id = "stream")
	    private WebElement stream;
	    public PersonalInformationPage locationInput() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", locationInput);
	        return this;
}
	    public PersonalInformationPage streamInput() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", streamInput);
	        return this;
}
	    public PersonalInformationPage backHomepageButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", backHomepageButton);
	        return this;
}
	    public PersonalInformationPage forwardExperienceButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", forwardExperienceButton);
	        return this;
}
	    public PersonalInformationPage personalDataClearButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", personalDataClearButton);
	        return this;
}
	    public PersonalInformationPage personalDataSaveButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", personalDataSaveButton);
	        return this;
}
	    public ExperiencePage completePersonalInformation(String locationChoice, String streamChoice) {
	    	dropdown(location, locationChoice);
	    	dropdown(stream, streamChoice);
	    	personalDataSaveButton();
	    	forwardExperienceButton();
			return new ExperiencePage(driver);
	    }

	    }

