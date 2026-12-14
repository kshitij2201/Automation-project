package com.practice;

import org.testng.annotations.Test;

public class Priority {

	@Test(priority = -1, enabled = false)
	void patientRegistration() {
		System.out.println("patint registration");
	}
	
	
    @Test(priority = 0, enabled = false)
	void patientdignosis() {
		System.out.println("patint dignosis");
	}

	@Test(priority = 1, enabled = true, dependsOnMethods = "patientRegistration" )
	void patientbloodreport() {
		System.out.println("patint blood report ");
	}

	@Test(priority = 3)
	void patientPrecription() {
		System.out.println("patint Precription");
	}

}
