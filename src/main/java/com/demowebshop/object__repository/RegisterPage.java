package com.demowebshop.object__repository; 

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {

    WebDriver driver;

    // Constructor
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locate Gender - Male
    @FindBy(id = "gender-male")
    private WebElement maleRadioButton;

    // Locate Gender - Female
    @FindBy(id = "gender-female")
    private WebElement femaleRadioButton;

    // Locate First Name
    @FindBy(id = "FirstName")
    private WebElement firstNameTextField;

    // Locate Last Name
    @FindBy(id = "LastName")
    private WebElement lastNameTextField;

    // Locate Email
    @FindBy(id = "Email")
    private WebElement emailTextField;

    // Locate Password
    @FindBy(id = "Password")
    private WebElement passwordTextField;

    // Locate Confirm Password
    @FindBy(id = "ConfirmPassword")
    private WebElement confirmPasswordTextField;

    // Locate Register Button
    @FindBy(id = "register-button")
    private WebElement registerButton;


    // Select Gender
    public void selectGender(String gender) {

        if (gender.equalsIgnoreCase("Male")) {
            maleRadioButton.click();

        } else if (gender.equalsIgnoreCase("Female")) {
            femaleRadioButton.click();

        } else {
            throw new IllegalArgumentException(
                "Invalid gender: " + gender);
        }
    }

    // Enter First Name
    public void enterFirstName(String firstName) {
        firstNameTextField.sendKeys(firstName);
    }

    // Enter Last Name
    public void enterLastName(String lastName) {
        lastNameTextField.sendKeys(lastName);
    }

    // Enter Email
    public void enterEmail(String email) {
        emailTextField.sendKeys(email);
    }

    // Enter Password
    public void enterPassword(String password) {
        passwordTextField.sendKeys(password);
    }

    // Enter Confirm Password
    public void enterConfirmPassword(String password) {
        confirmPasswordTextField.sendKeys(password);
    }

    // Click Register Button
    public void clickOnRegisterButton() {
        registerButton.click();
    }


    // Complete Registration Form
    public void registerAsNewUser(
            String gender,
            String firstName,
            String lastName,
            String email,
            String password) {

        selectGender(gender);
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterPassword(password);
        enterConfirmPassword(password);
    }
}
