package com.demowebshop.object__repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    // Declare WebDriver reference
    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    // Locate Email text field
    @FindBy(id = "Email")
    private WebElement emailTextField;

    // Locate Password text field
    @FindBy(id = "Password")
    private WebElement passwordTextField;

    // Locate Login button
    @FindBy(xpath = "//input[@value='Log in']")
    private WebElement loginButton;
    
    // Remember Me checkbox
    @FindBy(id = "RememberMe")
    private WebElement rememberMeCheckbox;

	// Getters
    public WebElement getEmailTextField() {
        return emailTextField;
    }

    public WebElement getPasswordTextField() {
        return passwordTextField;
    }

    public WebElement getLoginButton() {
        return loginButton;
    }
    
    public WebElement getRememberMeCheckbox() {
		return rememberMeCheckbox;
	}

    // Business logic for email and password
    public void loginAsValidUser(
            String validEmail,
            String validPassword) {
        emailTextField.sendKeys(validEmail);
        passwordTextField.sendKeys(validPassword);
    }
    
    // Click Login button
    public void clickOnLoginButton() {
    	loginButton.click();
	}
    
    // Select Remember Me checkbox
    public void clickOnRememberMeCheckbox() {
    	
    	  if (rememberMeCheckbox.isSelected()) {
	            rememberMeCheckbox.click();
	        }
	}
    
    
}
