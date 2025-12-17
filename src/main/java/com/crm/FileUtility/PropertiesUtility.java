package com.crm.FileUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertiesUtility {
public static Properties prop;
	
	public static String get(String key)
	{
                try 
		{
			FileInputStream f = new FileInputStream("C:\\Seleniun\\com.crm.OrangeHRMENE\\src\\test\\resources\\config.properties");
			prop = new Properties();
			prop.load(f);
		} 
		catch (Exception e) 
		{
			throw new RuntimeException(" FAILED to load config.properties file!", e);
		} 
		return prop.getProperty(key);
	}
}
