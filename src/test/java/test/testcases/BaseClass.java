package test.testcases;

import java.io.File;
import java.io.IOException;
//import java.util.concurrent.TimeUnit;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;


import test.utilities.ReadConfig;

//import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	ReadConfig readconfig=new ReadConfig(); // This class called from ReadConfig.java from Utility package.
	//so that it can inherit the all data and we can remove the hard coded from base class as commented below.
	
//	public String baseURL="https://demo.guru99.com/v4/index.php";
//	public String username="mngr515859";
//	public String password="udebyzE";
//	public static WebDriver driver;
	
	public String baseURL= readconfig.getApplicationURL();
	public String username= readconfig.getUserName();
	public String password= readconfig.getPassword();
	public static WebDriver driver;
	
	 Logger Logger;
	
	//Setup Method
	 @Parameters("browser")
	@BeforeClass
	public void setup(String browser)//above I have defined browser as string parameter.
	{
		//WebDriverManager.chromedriver().setup();
	//System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"//Drivers//chromedriver.exe");
			Logger = org.apache.log4j.Logger.getLogger("testl");
			PropertyConfigurator.configure("Log4j.properties");
		 
			if(browser.equals("chrome"))
					{
	System.setProperty("webdriver.chrome.driver",readconfig.getChromepath());
		//to fix error used below 2 lines: java.io.IOException: Invalid Status code=403 text=Forbidden
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--remote-allow-origins=*");
	driver = new ChromeDriver(opt);
	//driver.manage().window().maximize();
			}
	
	else if(browser.equals("firefox"))
	{
		System.setProperty("webdriver.gecko.driver", readconfig.getFirefoxpath());
		driver = new FirefoxDriver();
	}
			//driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
			driver.get(baseURL);
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
	
	public void captureScreen(WebDriver driver, String tname) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File target = new File(System.getProperty("user.dir")+ "/Screenshots/" + tname + ".png");
		FileUtils.copyFile(source, target);
		System.out.println("Screenshot Taken");
		
	}
	// //randomstring() will return string of 8 chars
		public String randomestring()
		{
			String generatedstring = RandomStringUtils.randomAlphabetic(8);
			return (generatedstring);
		}
		
		
		public static String randomenum()
		{
			String generatedstring2 = RandomStringUtils.randomNumeric(4);
			return (generatedstring2);
		}
	
}
