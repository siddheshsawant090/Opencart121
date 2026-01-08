package testCases;

import static org.testng.Assert.assertFalse;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegisterationPage;
import pageObjects.HomePage;
import testBase.BaseClass;


public class TC001_AccountRegistrationTest extends BaseClass{
	
	
	
	@Test(groups= {"Regression","Master"})
	public void verify_Account_registration()
	{
		logger.info("**** Starting TC01_AccountRegestrationTest****");
		logger.debug("This is a debug log message");
		
		try
		{
			HomePage hp = new HomePage(driver);
			hp.clickMyaccount();
			logger.info("Clicked on MyAccount link");
			hp.clickRegister();
			logger.info("Clicked on Register link");
		
			AccountRegisterationPage regpage = new AccountRegisterationPage(driver);
			logger.info("Providing customer details....");
			regpage.setFirstname(randomeString().toUpperCase()); //regpage.setFirstname("John");
			regpage.setLastName(randomeString().toUpperCase()); //regpage.setLastName("Benjamin");
			regpage.setTelephone(randomeNumber());
			regpage.setEmail(randomeString()+"@gmail.com"); //randomly generated email
		
			String password = randomeAlphaNumeric();
			regpage.setPassword(password);
			regpage.setConfirmpassword(password);
			regpage.setPrivacyPolicy();
			regpage.clickContinue();
		
			logger.info("Validating expected message");
			String confmsg = regpage.getConfirmationMsg();
			
			if(confmsg.equals("Your Account Has Been Created!!"))
			{
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("Test failed");
				logger.debug("debug logs..");
				Assert.assertTrue(false);
							
			}
			//Assert.assertEquals(confmsg, "Your Account Has Been Created!!", "confirmation message mismatch");
			//logger.info("Test passed");
		}
		
	
		catch (Exception e)
		{
			//logger.error("test failed: "+ e.getMessage());
			//Assert.fail("Test failed: "+ e.getMessage());
			//logger.debug("debug logs");
			Assert.fail();
			
		}
		finally
		{
			logger.info("****Finished TC001_AccountRegistrationTest****");	
		}
	

	}
	
	
	

}
