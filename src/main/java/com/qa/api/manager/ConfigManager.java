package com.qa.api.manager;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
	
	private static Properties prop = new Properties();
	
	static {
		String envName = System.getProperty("env", "prod");
		System.out.println("🟢🟢🟢*******  Running Testcases on "+envName+ " environment ***********🟢🟢🟢");
		String fileName = "config_"+envName+".properties";
		InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream(fileName);
		
		if(input!=null) {
			try {
				prop.load(input);
				System.out.println("Config Properties are =>>>>>> " + prop);
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
	}

	public static String get(String key) {
		String value = prop.getProperty(key);

	    if (value == null || value.trim().isEmpty()) {
	        throw new RuntimeException(
	            "Missing or empty property: " + key
	        );
	    }

	    return value.trim();
	}

	public static void set(String key, String value) {
		prop.setProperty(key, value);
	}

}
