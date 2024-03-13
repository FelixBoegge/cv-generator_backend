package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
//		visit("http://localhost:3000");
	}
    @FindBy(id = "newCVButton")
    private WebElement CreateCV;
    
    @FindBy(id = "navbarDropdownLogin")
    private WebElement loginDropdown;

    @FindBy(id = "navbarDropdownRegister")
    private WebElement registerDropdown;

    @FindBy(xpath = "//a[normalize-space()='Login']")
    private WebElement loginLink;

    @FindBy(xpath = "//a[normalize-space()='Register']")
    private WebElement registerLink;

    @FindBy(xpath = "//a[normalize-space()='Users dashboard']")
    private WebElement userDashboardLink;

    @FindBy(id = "navbarBrand")
    private WebElement fdmCvGeneratorLink;

    @FindBy(xpath = "//a[normalize-space()='Account']")
    private WebElement accountLink;


    
    public HomePage login() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", loginDropdown);
        return this;
}
    public HomePage register() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", registerDropdown);
        return this;
}
    
    public HomePage userDashboard() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", userDashboardLink);
        return this;
}
    public HomePage fdmCvGenerator() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", fdmCvGeneratorLink);
        return this;
}
    public HomePage account() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", accountLink);
        return this;
}
    
    public HomePage loginAfterAccount() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", loginLink);
        return this;
}
    public HomePage registerAfterAccount() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", registerLink);
        return this;
    }
    public HomePage CreateCV() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", CreateCV);
        return this;
    }
    public PersonalInformationPage CreateCVtwo() {
        JavascriptExecutor executor = (JavascriptExecutor)driver;
        executor.executeScript("arguments[0].click();", CreateCV);
        return new PersonalInformationPage(driver);
    }
}