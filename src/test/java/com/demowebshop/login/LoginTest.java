
package com.demowebshop.login;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.demowebshop.object__repository.LoginPage;
import com.demowebshop.object__repository.LoginResultPage;
import com.demowebshop.object__repository.WelcomePage;
import com.demoworkshoputilities.utilities.BaseClass;
import com.demoworkshoputilities.utilities.BaseTest;
import com.demoworkshoputilities.utilities.JavaUtility;
import com.demoworkshoputilities.utilities.ScreenshotUtility;

public class LoginTest extends BaseClass{
//public class LoginTest extends BaseTest{

@Test(groups = {"Smoke", "Regression"})
	public  void loginTestScript() throws InterruptedException, FileNotFoundException, IOException {
		// create the utility class
	        JavaUtility ju = new JavaUtility();
	        ScreenshotUtility su = new ScreenshotUtility(driver);
	        WelcomePage wp = new WelcomePage(driver);
	        LoginPage lp = new LoginPage(driver);
	        LoginResultPage lrp = new LoginResultPage(driver);
	     // Temporary failure to test screenshot capture
	     // Assert.fail("Testing automatic screenshot capture");
	        
	        // Click on Login Link
	        wp.clickOnLoginLink();
	        
	        // Enter valid Email and valid password
	        lp.loginAsValidUser(Validemail, Validpassword);

	        // Click Remember Me Checkbox
	        lp.clickOnRememberMeCheckbox();

	        // Click Login Button
	        lp.clickOnLoginButton();

	        try {
	        	// Wait for successful login
	
	        	wu.waitForVisibility(By.linkText(Validemail));
	
	        	if (lrp.verifyLoginSuccessful()) {
	        		System.out.println("Login Successful!");
	        	}

	        } catch (TimeoutException e) {
	        	System.out.println("Login Failed!");
	        	// Capture screenshot
	        	su.captureScreenshot(
	        			"LoginFailed_" + ju.getTimeStamp()
	        			);
	        } 
	        }
		}
