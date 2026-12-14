package com.demowebshop.utilities;

import java.util.Random;

public class JavaUtility {

	// Generate random no 
	public int getRandomNo() {
		Random random = new Random();
		return random.nextInt(999999);	
	}
}
