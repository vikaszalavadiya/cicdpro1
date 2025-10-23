package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import pageObjects.LoginPage;

public class ConfigReader {
	private static Properties prop;

	static {
		// ==================================================
		// Read the Config Properties file
		// ==================================================
		// Create Properties object	
	
		try {
			prop = new Properties();
			// Load Property file
			FileInputStream fis;
			fis = new FileInputStream(System.getProperty("user.dir") + "//src/main//java//resources//config.properties");
			prop.load(fis);	
		} 
		catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	
	public static String get(String key) {
		String outkey;
		
		// get the data from properties file
		outkey =  prop.getProperty(key);
        return outkey;
    }
}
