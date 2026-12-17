package com.practice;

import java.sql.Time;

import org.testng.annotations.Test;

public class Priority {

	@Test(priority = -1, enabled = false, alwaysRun = true)
	void patientRegistration() {
		System.out.println("patint registration");
	}
	
	
    @Test(priority = 0, enabled = true, invocationCount = 100, timeOut = 500)
	void patientdignosis() {
		System.out.println("patint dignosis");
	}

	@Test(priority = 1, enabled = true)
	void patientbloodreport() {
		System.out.println("patint blood report ");
	}

	@Test(priority = 5, dependsOnMethods = "patientdignosis")
	void patientPrecription() {
		System.out.println("patint Precription");
	}

}
