package com.demowebshop.object_repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	WebDriver driver;

    public RegisterPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }
    
    @FindBy(id="gender-male")
    private WebElement maleRadioButton;
    
    @FindBy(id="gender-female")
    private WebElement femaleRadioButton;
    
    @FindBy(id="FirstName")
    private WebElement firstNameTextfield;
    
    @FindBy(id="LastName")
    private WebElement lastNameTextfield;
    
    @FindBy(id="Email")
    private WebElement emailTextfield;
    
    @FindBy(id="Password")
    private WebElement passwordTextfield;
    
    @FindBy(id="ConfirmPassword")
    private WebElement confirmPasswordTextfield;
    
    @FindBy(id="register-button")
    private WebElement registerButton;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getMaleRadioButton() {
		return maleRadioButton;
	}

	public WebElement getFemaleRadioButton() {
		return femaleRadioButton;
	}

	public WebElement getFirstNameTextfield() {
		return firstNameTextfield;
	}

	public WebElement getLastNameTextfield() {
		return lastNameTextfield;
	}

	public WebElement getEmailTextfield() {
		return emailTextfield;
	}

	public WebElement getPasswordTextfield() {
		return passwordTextfield;
	}

	public WebElement getConfirmPasswordTextfield() {
		return confirmPasswordTextfield;
	}

	public WebElement getRegisterButton() {
		return registerButton;
	}
	
	//Business logic 
	public void clickonregisterButton() {
		registerButton.click();
	}
	
	public void RegisterAsNewUser(String gender, String firstName , String LastName, String EmailA, String EmailB , String Password, String generatedEmail) {
		if (gender.equalsIgnoreCase("male")) {
			maleRadioButton.click();
		}
		else {
		femaleRadioButton.click();	
		}
		firstNameTextfield.sendKeys(firstName);
		lastNameTextfield.sendKeys(LastName);
		emailTextfield.sendKeys(EmailA+System.currentTimeMillis()+EmailB);
		passwordTextfield.sendKeys(Password);
		confirmPasswordTextfield.sendKeys(Password);
		registerButton.click();

	}
    
    
    
}
