package com.fdmgroup.Tests;

import java.time.Duration;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;

import com.fdmgroup.CVGenerator.pages.LoginPage;
import com.fdmgroup.CVGenerator.pages.UsersPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	protected WebDriver driver;
	
	
//	LoginPage loginPage;
	
    @BeforeEach
    public void webdrivermanagerSetup() {
    	WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
//        loginPage = new LoginPage(driver);
//        driver.get("http://localhost:3000");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
//		new LoginPage(driver).login("test.testowy@wp.pl", "Admin123");
//        new UsersPage(driver).userPageEnter();
}
    
    
    @AfterEach
    public void baseAfterMethod() {
        driver.manage().deleteAllCookies();
        driver.quit();
        }
    }

