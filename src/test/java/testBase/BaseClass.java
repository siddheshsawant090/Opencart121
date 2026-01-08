package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import org.apache.logging.log4j.LogManager; //Log4j
import org.apache.logging.log4j.Logger; //Log4j


public class BaseClass {

	// baseclass is parent class of all test classes.

	public WebDriver driver;
	public Logger logger;
	public Properties p;

	@BeforeClass(groups= {"Sanity","Regression","Mater","Dataprovider"}) //Step8 groups added
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException {
		
		logger = LogManager.getLogger(this.getClass()); //Log4j2
		
	
		FileReader file = new FileReader("./src//test//resources//config.properties");
		//(./ represents current project location)
		p = new Properties();
		p.load(file);
		
		//for grid set up if grid nodes are remote for standalone and remote setup
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
		DesiredCapabilities capabilities = new DesiredCapabilities();
		
		//os
		if (os.equalsIgnoreCase("windows"))
		{
			capabilities.setPlatform(Platform.WIN11);
		}
		else if (os.contentEquals("linux"))
		{
			capabilities.setPlatform(Platform.LINUX);
		}
		else if (os.equalsIgnoreCase("mac"))
		{
			capabilities.setPlatform(Platform.MAC);
		}
		else 
		{
			System.out.println("No matching OS");
			return;
		}
		
		//for remote browser
		switch (br.toLowerCase())
		{
		case "chrome" : capabilities.setBrowserName("chrome"); break;
		case "edge" : capabilities.setBrowserName("MicrosoftEdge"); break;
		case "firefox" : capabilities.setBrowserName("firefox"); break;
		default: System.out.println("No matching browser"); return;
		}
		
		driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);
		} 
		
		//local grid
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			//browser
			switch(br.toLowerCase())
			{
			case "chrome" : driver = new ChromeDriver(); break;
			case "edge" : driver = new EdgeDriver(); break;
			case "firefox" : driver = new FirefoxDriver(); break;
			default : System.out.println("Invalid browser"); return;
			}
			
		}
		
				
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//driver.get("https://tutorialsninja.com/demo");
		driver.get(p.getProperty("appURL1")); // reading URL from config. properties file
		driver.manage().window().maximize();

	}

	@AfterClass(groups= {"Sanity","Regression","Master","Dataprovider"}) //Step8 groups added
	public void tearDown() {
		driver.close();
	}

	public String randomeString() {

		String generatedString = RandomStringUtils.randomAlphabetic(10);
		return generatedString;
	}

	public String randomeNumber() {
		String generatedNumber = RandomStringUtils.randomAlphanumeric(5);
		return generatedNumber;
	}

	public String randomeAlphaNumeric() {
		// String generatedAlphanumeric = RandomStringUtils.randomAlphanumeric(10);
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		String generatedNumber = RandomStringUtils.randomAlphanumeric(10);
		return (generatedString + "@" + generatedNumber);
	
	}
	
	public String captureScreen(String tname)
	{
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\sceenshots\\"+tname +"_"+ timeStamp +".png";
		File targetFile = new File(targetFilePath);
		
		sourceFile.renameTo(targetFile);
		
		return targetFilePath;
	}

}
