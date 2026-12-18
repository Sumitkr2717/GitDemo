package test.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class AddCustomerPage {
	
	WebDriver ldriver;
	
	public AddCustomerPage(WebDriver rdriver)
	{
		ldriver=rdriver;
		PageFactory.initElements(rdriver, this);
	}
	@CacheLookup
	@FindBy(how = How.XPATH, using="/html[1]/body[1]/div[3]/div[1]/ul[1]/li[2]/a[1]")
	WebElement lnkAddNewCustomer;
	
	@CacheLookup
	@FindBy(how = How.NAME, using="name")
	WebElement txtCustomerName;
	
	@CacheLookup
	@FindBy(how = How.NAME, using="rad1")
	WebElement rGender;
	
	@CacheLookup
	@FindBy(how = How.ID_OR_NAME, using="dob")
	WebElement txtdob;
	
	@CacheLookup
	@FindBy(how = How.NAME, using="addr")
	WebElement txtaddr;
	
	@FindBy(how = How.NAME, using="city")
	WebElement txtcity;
	
	@FindBy(how = How.NAME, using="state")
	WebElement txtstate;
	
	@FindBy(how = How.NAME, using="pinno")
	WebElement txtpinno;
	
	@FindBy(how = How.NAME, using="telephoneno")
	WebElement txttelephoneno;
	
	@FindBy(how = How.NAME, using="emailid")
	WebElement txtemailid;
	
	@FindBy(how = How.NAME, using="password")
	WebElement txtpassword;
	
	@FindBy(how = How.NAME, using="sub")
	WebElement btnsubmit;
	
//	@FindBy(how = How.NAME, using="reset")
//	WebElement btnreset;
	
	public void clickAddNewCustomer()
	{
		lnkAddNewCustomer.click();
	}
	
	public void custName(String cname)
	{
		txtCustomerName.sendKeys(cname);
	}
	
	public void custGender(String cgender)
	{
		rGender.click();
	}
	
	public void custdob(String mm, String dd, String yy)
	{
		txtdob.sendKeys(mm);
		txtdob.sendKeys(dd);
		txtdob.sendKeys(yy);
	}
	
	public void custadd(String cadd)
	{
		txtaddr.sendKeys(cadd);
	}
	
	public void custcity(String ccity)
	{
		txtcity.sendKeys(ccity);
	}
	
	public void custstate(String cstate)
	{
		txtstate.sendKeys(cstate);
	}
	
	public void custpin(String cpinno)
	{
		txtpinno.sendKeys(String.valueOf(cpinno));
	}
	
	public void custphone(String ctelephoneno)
	{
		txttelephoneno.sendKeys(String.valueOf(ctelephoneno));
	}
	public void custemail(String cemail)
	{
		txtemailid.sendKeys(cemail);
	}
	
	public void custpassword(String cpassword)
	{
		txtpassword.sendKeys(cpassword);
	}
	
	public void custsubmit()
	{
		btnsubmit.click();
	}
	
//	public void custreset()
//	{
//		btnreset.click();
//	}
	
	
	
}
