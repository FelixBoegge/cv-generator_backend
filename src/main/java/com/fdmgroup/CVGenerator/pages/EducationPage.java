package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EducationPage extends BasePage  {

		

		public EducationPage(WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000/education");
		}
		
		ExperiencePage experiencePage;
		SkillsPage skillsPage;
	
	 	@FindBy(id = "degree")
	    private WebElement degree;

	    @FindBy(id = "studyTitle")
	    private WebElement studyTitle;

	    @FindBy(id = "universityName")
	    private WebElement universityName;

	    @FindBy(id = "universityPlace")
	    private WebElement universityPlace;

	    @FindBy(id = "thesisTitle")
	    private WebElement thesisTitle;

	    @FindBy(id = "startDate")
	    private WebElement startDate;

	    @FindBy(id = "endDate")
	    private WebElement endDate;

	    @FindBy(id = "ongoing")
	    private WebElement ongoing;

	    @FindBy(id = "keyModule")
	    private WebElement keyModule;

	    @FindBy(id = "educationClearButton")
	    private WebElement educationClearButton;

	    @FindBy(id = "educationSaveButton")
	    private WebElement educationSaveButton;

	    @FindBy(id = "backExperienceButton")
	    private WebElement backExperienceButton;

	    @FindBy(id = "forwardSkillsButton")
	    private WebElement forwardSkillsButton;

	    @FindBy(id = "keyModuleAddButton")
	    private WebElement keyModuleAddButton;
	
	    
	    public EducationPage presseEducationClearButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", educationClearButton);
	        return this;
	    }
	    public EducationPage pressEducationSaveButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", educationSaveButton);
	        return this;
	    }
	    public ExperiencePage pressBackExperienceButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", backExperienceButton);
	        return experiencePage;
	    }
	    public SkillsPage pressForwardSkillsButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", forwardSkillsButton);
	        return skillsPage;
	    }
	    public EducationPage pressKeyModuleAddButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", keyModuleAddButton);
	        return this;
	    }
	    public void fillEducation() {
	    	type(degree, "Master");
	    	type(studyTitle, "Management");
	    	type(universityName, "UJ");
	    	type(universityPlace, "Krakow");
	    	type(thesisTitle, "Outdoor Project Management");
	    	type(startDate,"10/2010");
	    	type(endDate,"10/2013");
	    	type(keyModule, "Economy");
	    	pressKeyModuleAddButton();
	    	pressEducationSaveButton();
	    }
	    public SkillsPage fillEducationtwo(String deg, String title, String uniName, String uniPlace, String thesis, String dateStart, String dateEnd, String module) {
	    	type(degree, deg);
	    	type(studyTitle, title);
	    	type(universityName, uniName);
	    	type(universityPlace, uniPlace);
	    	type(thesisTitle, thesis);
	    	type(startDate,dateStart);
	    	type(endDate,dateEnd);
	    	type(keyModule, module);
	    	pressKeyModuleAddButton();
	    	pressEducationSaveButton();
	    	pressForwardSkillsButton();
			return new SkillsPage(driver);
	    }
}
