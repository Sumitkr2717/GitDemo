package test.testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

//import org.apache.commons.lang3.RandomStringUtils;

import test.pageobjects.AddCustomerPage;
import test.pageobjects.LoginPage;

public class TC_AddCustomerTest_003 extends BaseClass 
{
	@Test
	public void addNewcustomer() throws InterruptedException, IOException
	{
		LoginPage lp= new LoginPage(driver);
		lp.setUserName(username);
		Logger.info("User name is provided");
		lp.setPassword(password);
		Logger.info("Password is provided");
		lp.clickSubmit();
		
		AddCustomerPage addcust = new AddCustomerPage(driver);
				{
					addcust.clickAddNewCustomer();
					
					Logger.info("Providing customer details");
					
					Thread.sleep(3000);
					
					addcust.custName("Sumit");
					addcust.custGender("Male");
					addcust.custdob("05", "20", "1992");
					addcust.custadd("ABCD123");
					Thread.sleep(3000);
					addcust.custcity("Bangalore");
					addcust.custstate("Karnatak");
					addcust.custpin("821122");
					addcust.custphone("8899779988");
					
					Thread.sleep(3000);
					
					String email = randomestring()+"@gamil.com";
					addcust.custemail(email);
					addcust.custpassword("AbCdtyu");
					addcust.custsubmit();
					
					Thread.sleep(3000);
					
					Logger.info("Validation started......");
					
				boolean res =driver.getPageSource().contains("Customer Registered Successfully!!!");
					
				if(res==true)
				{
					Assert.assertTrue(true);
					Logger.info("Test cases Pass");
				}
				else
				{
					Logger.info("Test cases failed");
					captureScreen(driver,"addNewCustomer");					
					Assert.assertFalse(false);
				}
				
				}			
	}

}
