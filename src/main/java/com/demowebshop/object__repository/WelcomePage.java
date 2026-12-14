package com.demowebshop.object__repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class WelcomePage {
	 // Step 1: Declare WebDriver reference
    WebDriver driver;

    // Step 2: Create constructor
    public WelcomePage(WebDriver driver) {

        this.driver = driver;

        // Initialize web elements
        PageFactory.initElements(driver, this);
    }
    
    // login page which is mention in welcome page 
    @FindBy(linkText = "Log in")
    private WebElement loginLink;

	public WebElement getLoginLink() {
		return loginLink;
	}
	
	 public void clickOnLoginLink() {
	        loginLink.click();
	 }
	 
	  // Register page which is mention in welcome page 
	 @FindBy(linkText = "Register")
	 private WebElement registerLink;

	 public WebElement getRegisterLink() {
		return registerLink;
	 }
	    
	 public void clickOnRegisterLink() {
		registerLink.click();
	 }
    
}
