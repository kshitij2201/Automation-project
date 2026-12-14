package com.practice;

import org.testng.annotations.Test;

public class HelperAttribute {

	@Test
	void testMethodA() {
		System.out.println("hello this is kshitij");
	}
	
	
    @Test(alwaysRun = true, dependsOnMethods = "testMethodA")
	void testMethodB() {
		System.out.println("Test method b excution");
	}
    
    @Test(alwaysRun = true, dependsOnMethods = "testMethodB")
	void testMethodC() {
		System.out.println("Test method C excution");
	}
    

}
