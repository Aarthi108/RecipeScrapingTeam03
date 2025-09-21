package com.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileReader{
	
	private final static String propertyFilePath = "./src/test/resources/Global.properties";
	
	private static Properties prop = new Properties();
	
	public static String getGlobalValue(String key) throws Throwable{
		
		FileInputStream fis = null;
		try{
			fis = new FileInputStream(propertyFilePath);
			prop.load(fis);
			
		}catch(IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Global.properties file not found or not loaded" + propertyFilePath);
		}finally {
			if (fis!=null) {
				try {
					fis.close();
				}catch(IOException e) {
				e.printStackTrace();
			}
		}
		
		}
		
		String value = prop.getProperty(key);
		if(value == null) {
			throw new RuntimeException("key '" + key  + "'not found in the properties file.");
		}
	return value;
	}
	
}


