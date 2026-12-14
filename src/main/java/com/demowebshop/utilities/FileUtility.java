package com.demowebshop.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {

	public String readKeyValue(String key) throws FileNotFoundException, IOException {
	 // Read the data from property file
    Properties property = new Properties();
    property.load(new FileInputStream("./src/test/resources/common_data/login.properties"));{
    	return property.getProperty(key);
    }
}
}
