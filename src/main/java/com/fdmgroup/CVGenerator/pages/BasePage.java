package com.fdmgroup.CVGenerator.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import lombok.Getter;

@Getter
public class BasePage {
	
	  protected WebDriver driver;

	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
    public BasePage visit(String url){
        driver.get(url);
        return this;
    }
	
	public WebElement find (WebElement element){
	        return element;
	    }
	 public void type(WebElement element, String text) {
		find(element).sendKeys(text);
	}
	 public void dropdown(WebElement dropdownName, String visibileText) {
	    	Select select = new Select(dropdownName);
	    	select.selectByVisibleText(visibileText);
	 }
}
