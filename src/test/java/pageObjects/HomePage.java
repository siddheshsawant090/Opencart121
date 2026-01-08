package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	WebDriver driver;
	//constructor
	
	public HomePage(WebDriver driver) //constructor invoke from BasePage class
	{
		super(driver);
	}
	
	//locator
	
	@FindBy(xpath="//span[normalize-space()='My Account']") WebElement linkMysccount;
	@FindBy(xpath="//a[normalize-space()='Register']") WebElement linkRegister;
	@FindBy(linkText = "Login") WebElement linkLogin; // login link added in step 5
	
	//action methods
	
	public void clickMyaccount()
	{
		linkMysccount.click();
	}
	
	public void clickRegister()
	{
		linkRegister.click();
	}
	
	public void clickLogin()
	{
		linkLogin.click();
	}

}
