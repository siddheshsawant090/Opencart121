package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	

	
	
	
	@Test(groups= {"Sanity","Master"})
	public void verify_Login()
	{
		logger.info("****Starting TC002_LoginTest****");
		
		
		try
		{
		//Home page
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		//Login page
		LoginPage lp = new LoginPage(driver);
		lp.setEmailAddress(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		//MyAccount Page
		
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExist();
		
		Assert.assertTrue(targetPage); //Assert.assertEquals(targetPage, true, "Login failed");
		//targetPage will return true. assert true will check if it's true or not. if not true test will fail.
		
		}
		catch (Exception e)
		{
			Assert.fail();
		}
		
		logger.info("****Finished TC002_LoginTest****");
	}
	

}
