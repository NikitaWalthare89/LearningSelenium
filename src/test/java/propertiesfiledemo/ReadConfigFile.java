package propertiesfiledemo;

import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfigFile {
	
	Properties properties;
	
	String path = "C:\\Users\\great\\eclipse-workspace\\Selenium\\src\\test\\java\\propertiesfiledemo\\config.properties";

	public ReadConfigFile() {
		try {
			properties = new Properties();
		 
		
			FileInputStream fis = new FileInputStream(path);
			properties.load(fis);
			
		} catch (Exception e)
		{
			e.printStackTrace();
		}
		}
	
	public String geturl()
	{
		String value = properties.getProperty("url");
		return value;
	}
	
	public String getusername()
	{
		String value = properties.getProperty("username");
		return value;
	}
	
	public String getpassword()
	{
		String value = properties.getProperty("password");
		return value;
	}
	
}
