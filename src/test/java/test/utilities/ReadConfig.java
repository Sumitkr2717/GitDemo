package test.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {
	
	Properties pro;
	
	//constructor
	public ReadConfig()
	{
		File src = new File("./Configuration/config.properties");
		
		try 
		{
			//FIleInputStream use to read the file config.properties.
			FileInputStream fis = new FileInputStream(src); 
				pro = new Properties();
				pro.load(fis); //to lead the data of config.properties.
		}
				catch(Exception e) //suppose file is not available at location that's why we put in try catch.
				{
					System.out.println("Exception is" + e.getLocalizedMessage());
				}
			
		}
	public String getApplicationURL()
	{
		String url = pro.getProperty("baseURL");
		return url;
	}
	public String getUserName()
	{
		String username = pro.getProperty("username");
		return username;
	}
	
	public String getPassword()
	{
		
		String password = pro.getProperty("password");
		return password;
	}
	public String getChromepath()
	{
		String chromepath = pro.getProperty("chromepath");
		return chromepath;
		
	}
	public String getFirefoxpath()
	{
		String Firefoxpath = pro.getProperty("Firefoxpath");
		return Firefoxpath;
	}
	
	
	}

