package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UsersPage extends BasePage {

	public UsersPage(WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000/users");
	}

	@FindBy(xpath = "//input[@id='formFirstName']")
    private WebElement firstNameSearchInput;

    @FindBy(xpath = "//input[@id='formLastName']")
    private WebElement lastNameSearchInput;

    @FindBy(xpath = "//button[normalize-space()='Search']")
    private WebElement searchButton;

    @FindBy(xpath = "//button[normalize-space()='Show All Users']")
    private WebElement showAllUsersButton;
    
    @FindBy(xpath = "//a[normalize-space()='Users dashboard']")
    private WebElement userPageEnter;
    
    
    public UsersPage userPageEnter() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", userPageEnter);
	        return this;
}
    public UsersPage searchButton() {
   	        JavascriptExecutor executor = (JavascriptExecutor)driver;
   	        executor.executeScript("arguments[0].click();", searchButton);
   	        return this;
    }
    public UsersPage showAllUsers() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", showAllUsersButton);
	        return this;
}
    
    
    public void fillFields(String fistName, String lastName){
    	type(firstNameSearchInput, "asdam");
    	type(lastNameSearchInput, "ikolajyczyk");
    	searchButton();
    }
    
    
    
    
    
    
    
}


