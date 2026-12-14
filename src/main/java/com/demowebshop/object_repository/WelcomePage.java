package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {

	WebDriver driver;

    public WelcomePage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }
    
    //linkText 
  	@FindBy(linkText = "kshitij2218@gmail.com")
  	private WebElement validUserEmailProfileLink;
  	
  	
  	public WebElement getValidUserEmailProfileLink() {
  		return validUserEmailProfileLink;
  	}
  	
  	
  	@FindBy(linkText = "Register")
  	private WebElement registerLink;

    public WebElement getRegisterLink() {
		return registerLink;
	}
    
    public void clickOnRegisterLink() {
		registerLink.click();
	}

	@FindBy(linkText = "Log in")
    private WebElement loginLink;

    public WebElement getLoginLink() {

        return this.loginLink;
    }

    public void clickOnLoginLink() {

        loginLink.click();
    }

}
