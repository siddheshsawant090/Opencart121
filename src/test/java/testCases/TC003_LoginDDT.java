package testCases;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.Dataproviders;

/*
 Data is valid -- login success - test pass - logout
               -- login fail - test fail
 
 Data is invalid -- login success - test fail - logout
                 -- login fail - test pass 
 */

public class TC003_LoginDDT extends BaseClass
{
	@Test(dataProvider = "LoginData", dataProviderClass=Dataproviders.class, groups="Dataprovider")
	//getting dataProviders from different class
		void verify_LoginDDT(String email, String pwd, String exp)
	{
		logger.info("***** Starting TC_003_LoginDDT *****");
		
		try
		{
		//HomePage
		
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		//LoginPage
		
		LoginPage lp = new LoginPage(driver);
		lp.setEmailAddress(email);
		lp.setPassword(pwd);
		lp.clickLogin();
		
		//MyAccountPage
		
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExist();
		
		if(exp.equalsIgnoreCase("valid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage==true)
			{
				macc.clickLogout();
				Assert.assertTrue(false);
			}
			else
			{
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("***** FInished TC_003_LoginDDT *****");

		}
		
	}

