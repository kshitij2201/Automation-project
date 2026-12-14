package com.demowebshop.object__repository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterResultPage {

    WebDriver driver;

    // Constructor
    public RegisterResultPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // Locate Registration Success Message
    @FindBy(css = "div.result")
    private WebElement registrationSuccessMessage;

    // Getter
    public WebElement getRegistrationSuccessMessage() {
        return registrationSuccessMessage;
    }

    // Verify Registration Successful
    public boolean verifyRegistrationSuccessful() {

        return registrationSuccessMessage.getText()
                .contains("Your registration completed");
    }
}
