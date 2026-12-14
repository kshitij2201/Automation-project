package com.demoworkshoputilities.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	public String readPropertyValue(String key) throws FileNotFoundException, IOException {
		
		// Create Properties object
		Properties property = new Properties();
		try(FileInputStream fis = new FileInputStream(FrameworkConstant.propertiesfilepath)) {
			property.load(fis);
		}
		return property.getProperty(key);	
	}
}
