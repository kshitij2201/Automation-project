
package com.demowebshop.login;

import java.io.FileNotFoundException;
import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;

public class loginTest extends BaseClass {
	@Test(groups = {"Regression","Smoke"})
    public void loginAsUser() throws FileNotFoundException, IOException, InterruptedException {


        WelcomePage wp = new WelcomePage(driver);
        LoginTest lp = new LoginTest(driver);
      
//        // Click on Login link
//        driver.findElement(By.linkText("Log in")).click();
        
        wp.clickOnLoginLink();

//        // Enter Email
//        driver.findElement(By.id("Email")).sendKeys(validEmail);
//
//        // Enter Password
//        driver.findElement(By.id("Password")).sendKeys(validPassword);
        
          lp.loginAssValidUser(validEmail, validPassword);

       // Select Remember Me checkbox
          WebElement rememberMe = driver.findElement(By.id("RememberMe"));
        if (!rememberMe.isSelected()) {
            rememberMe.click();
        }

//        // Click Login button
//        driver.findElement(By.xpath("//input[@value='Log in']")).click();
          lp.getLoginButton();

        // Wait for 3 seconds
        Thread.sleep(3000);

//        // Verify Login
//        String expectedEmail = "kshitij2218@gmail.com";
//
//        WebElement email = driver.findElement(
//            By.linkText("kshitij2218@gmail.com")
//        );
//        
//        String actualEmail = email.getText();

        if (wp.getValidUserEmailProfileLink().isDisplayed()) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Login Failed!");
        }

    
    }
}
