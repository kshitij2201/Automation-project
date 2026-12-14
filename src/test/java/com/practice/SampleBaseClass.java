package com.practice;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

public class SampleBaseClass {
	
	public WebDriver driver;
	
	
	@BeforeSuite
	public void configBeforeSuite() {
	System.out.println("initilizing before suite");	
	}
	
	@BeforeTest
	public void configBeforeTest() {
	System.out.println("initilizing beofre test ");	
	}
	
	@BeforeClass
	public void configBeforeClass() {
	System.out.println("initilizing before Class ");	
	}
	
	@BeforeMethod
	public void configBeforeMethod() {
	System.out.println("initilizing before method");	
	}
	
	
	
	@AfterMethod
	public void configAfterMethod() {
		System.out.println("Termanating after  method");
	}
	
	@AfterClass
	public void configAfterClass() {
		System.out.println("Termanating after  class");
	}
	@AfterTest
	public void configAfterTest() {
		System.out.println("Termanating after test ");
	}
	@AfterSuite
	public void configAfterSuite() {
		System.out.println("Termanating after suite");
	}


}
