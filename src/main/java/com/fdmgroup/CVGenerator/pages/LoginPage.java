package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000");

	}

    @FindBy(xpath = "//input[@id='formBasicEmail']")
    protected WebElement emailLoginInput;

    @FindBy(xpath = "//input[@id='formBasicPassword']")
    protected WebElement passwordLoginInput;

    @FindBy(xpath = "//button[normalize-space()='Login']")
    protected WebElement loginButton;
    
    @FindBy(xpath = "//a[@id='navigate-to-login']")
    protected WebElement startLogin;
    
    public LoginPage loginButton() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", loginButton);
        return this;
    }
    public LoginPage startLogin() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", startLogin);
        return this;
    }
    
   public void login(String email, String password) {
		startLogin();
	   	type(emailLoginInput, email);
	   	type(passwordLoginInput, password);
	   	loginButton();
    }
   
   
   public HomePage logintwo(String email, String password) {
	startLogin();
   	type(emailLoginInput, email);
   	type(passwordLoginInput, password);
   	loginButton();
	return new HomePage(driver);
   }
    
}

