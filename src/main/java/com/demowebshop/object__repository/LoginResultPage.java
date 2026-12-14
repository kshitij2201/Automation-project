package com.demowebshop.object__repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginResultPage {

    WebDriver driver;

    // Constructor
    public LoginResultPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locate logged-in user's email link
    @FindBy(xpath = "//a[contains(@class,'account')]")
    private WebElement loggedInUserEmail;

    // Getter
    public WebElement getLoggedInUserEmail() {
        return loggedInUserEmail;
    }

    // Verify successful login
    public boolean verifyLoginSuccessful() {
        return loggedInUserEmail.isDisplayed();
    }
}
