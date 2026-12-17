package com.demowebshop.register;

import java.io.IOException;
import java.util.NoSuchElementException;

import org.testng.annotations.Test;

import com.demowebshop.object__repository.RegisterPage;
import com.demowebshop.object__repository.RegisterResultPage;
import com.demowebshop.object__repository.WelcomePage;
import com.demoworkshoputilities.utilities.BaseClass;
import com.demoworkshoputilities.utilities.BaseTest;
import com.demoworkshoputilities.utilities.ExcelUtility;
import com.demoworkshoputilities.utilities.JavaUtility;
import com.demoworkshoputilities.utilities.ScreenshotUtility;

public class RegisterTest extends BaseClass {
@Test(groups = {"Smoke"})
	public  void newUserResgister() throws IOException {
		
    //create the utility object of Excel utility 
	ExcelUtility eu = new ExcelUtility();
	
	String Gender = eu.readExcelFile("Register", 1, 0);
	String FirstName = eu.readExcelFile("Register", 1, 1);
	String LastName = eu.readExcelFile("Register", 1, 2);
	String EmailA = eu.readExcelFile("Register", 1, 3);
	String EmailB = eu.readExcelFile("Register", 1, 4);
	String Password = eu.readExcelFile("Register", 1, 5);
	String ValidEmail = EmailA+System.currentTimeMillis()+EmailB;
  	
  	 // Create WaitUtility object
  	JavaUtility ju = new JavaUtility();
  	
  	 // Create takescreenshootUtility object
  	ScreenshotUtility su = new ScreenshotUtility(driver);
  	
  	WelcomePage wp = new WelcomePage(driver);
  	RegisterPage rp = new RegisterPage(driver);
  	RegisterResultPage rrp = new RegisterResultPage(driver);
    


    // Click on Register link
    wp.clickOnRegisterLink();
    
    // Fill and submit registration form
    rp.registerAsNewUser(Gender, FirstName, LastName, ValidEmail, Password);
    
       
    // Click Register button
    rp.clickOnRegisterButton();

    try {
    	  // Verify Registration    
        if (rrp.verifyRegistrationSuccessful()) {

            System.out.println("Registration Successful!");
         // Write generated email into Excel
           eu.writeExcelFile("Register", 1, 6, ValidEmail);
        } else {
            System.out.println("Registration Failed!"); 
            // Capture screenshot
            su.captureScreenshot(
                "LoginFailed_" + ju.getTimeStamp()
            );
            }
		
	} catch (NoSuchElementException e) {
		   System.out.println("Registration failed: " + e.getMessage());
		   // Capture screenshot
		   su.captureScreenshot(
				    "RegistrationFailed_" + ju.getTimeStamp()
				);
	}
    
    
    String url = wdu.getCurrentUrl();
    String title = wdu.getTitle();
    String parentWindow = wdu.getWindowHandle();
   
    System.out.println(url);
    System.out.println(title);
    System.out.println(parentWindow);
	}

}
