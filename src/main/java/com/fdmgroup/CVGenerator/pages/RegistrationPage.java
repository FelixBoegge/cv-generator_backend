package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000");
	}
	 @FindBy(xpath = "//input[@id='formBasicEmail']")
	    private WebElement emailRegisterInput;

	    @FindBy(xpath = "//input[@id='formBasicFirstName']")
	    private WebElement firstNameInput;

	    @FindBy(xpath = "//input[@id='formBasicLastName']")
	    private WebElement lastNameInput;

	    @FindBy(xpath = "//input[@id='formBasicPassword']")
	    private WebElement passwordRegisterInput;

	    @FindBy(xpath = "//input[@id='formBasicConfirmPassword']")
	    private WebElement confirmPasswordInput;

	    @FindBy(id = "navigate-to-registration")
	    private WebElement registerButton;
	    
	    @FindBy(xpath = "//button[normalize-space()='Register']")
	    private WebElement submitRegistration;
	    
	    public RegistrationPage registerButton() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", registerButton);
	        return this;
}
	    public RegistrationPage submitRegistration() {
	        JavascriptExecutor executor = (JavascriptExecutor)driver;
	        executor.executeScript("arguments[0].click();", submitRegistration);
	        return this;
}

	    
	    
	    
	    
	    public void register( String email,String firstName, String lastName, String password, String passwordRepeat) {
	    	type(emailRegisterInput, email);
	    	type(firstNameInput, firstName);
	    	type(lastNameInput, lastName);
	    	type(passwordRegisterInput, email);
	    	type(confirmPasswordInput, password);
	    	submitRegistration();
	    }
	    
	    
}