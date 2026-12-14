package com.demowebshop.register;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.demowebshop.object_repository.RegisterPage;
import com.demowebshop.object_repository.RegisterResultPage;
import com.demowebshop.object_repository.WelcomePage;
import com.demowebshop.utilities.BaseClass;
import com.demowebshop.utilities.FileUtility;
import com.demoworkshoputilities.utilities.ExcelUtility;

public class RegisterTest extends BaseClass {
	@Test(groups = {"Regression","Smoke"})
	public void loginAsValidUser() throws FileNotFoundException, IOException {
	    
		FileUtility fu = new FileUtility();
		
	    String url = fu.readKeyValue("applicationUrl");
	    String browserName = fu.readKeyValue("browser");
       
	    // Read the data form excel file 
	    ExcelUtility eu = new ExcelUtility();
	    String gender = eu.readCellData("Register", 1, 0);
	    String FirstName = eu.readCellData("Register", 1, 1);
	    String LastName = eu.readCellData("Register", 1, 2);
	    String EmailA = eu.readCellData("Register", 1, 3);
	    String EmailB = eu.readCellData("Register", 1, 4);
	    String Password = eu.readCellData("Register", 1, 5);

	    String generatedEmail = EmailA + System.currentTimeMillis() + EmailB;

	    System.out.println("Gender: " + gender);
	    System.out.println("Generated Email: " + generatedEmail);
	    
		 // Launch Chrome browser
        WebDriver driver;
        
        if (browserName.contains("chrome")) {
			driver = new ChromeDriver();
		}
        else if (browserName.contains("edge")) {
			driver = new EdgeDriver();

		} else if (browserName.contains("firefox")) {
			driver = new FirefoxDriver();
		} else {
			throw new IllegalArgumentException("invalid browser name"+browserName);
		}
     
        RegisterPage rp = new RegisterPage(driver);
        WelcomePage wp = new WelcomePage(driver);
        RegisterResultPage rrp = new RegisterResultPage(driver);
        
        // Maximize browser
        driver.manage().window().maximize();
        
     // Implicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open registration page
        driver.get(url);
       
        
//     // Click on Register link
//        driver.findElement(By.linkText("Register")).click();
        
        wp.clickOnRegisterLink();
        
        rp.RegisterAsNewUser(gender, FirstName, LastName, EmailA, EmailB, Password, generatedEmail);

        // Select Male
        
//        if (gender.equalsIgnoreCase("Male")) {
//       driver.findElement(By.id("gender-male")).click();
//        	rp.getMaleRadioButton();
//		}
//        else {
//       driver.findElement(By.id("gender-female")).click();
//        	rp.getFemaleRadioButton();
//        }
//     
//        // Enter First Name
//        driver.findElement(By.id("FirstName")).sendKeys(FirstName);
//
//        // Enter Last Name
//        driver.findElement(By.id("LastName")).sendKeys(LastName);
//
//        
//
//        driver.findElement(By.id("Email")).sendKeys(generatedEmail);
//        
//        // Enter Password
//        driver.findElement(By.id("Password")).sendKeys(Password);
//
//        // Enter Confirm Password
//        driver.findElement(By.id("ConfirmPassword")).sendKeys(Password);
//
//        // Click Register button
//        driver.findElement(By.id("register-button")).click();

        // Verify registration result
//        WebElement result = driver.findElement(By.className("result"));
        

        if (rrp.getRegistrationSuccessMessage().getText()
                .contains("Your registration completed")) {

            System.out.println("Registration Successful!");

            // Write generated email into Excel column G
            eu.writeCellData("Register", 1, 6, generatedEmail);
            System.out.println("Email saved successfully in Excel!");

        } else {
            System.out.println("Registration Failed!");
        }
        
        // Close browser
        driver.quit();
		

	}

}
