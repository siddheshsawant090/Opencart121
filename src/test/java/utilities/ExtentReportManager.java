package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
//import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/*import org.apache.commons.mail.DefaultAuthenticator;
import org.apache.commons.mail.ImageHtmlEmail;
import org.apache.commons.mail.resolver.DataSourceUrlResolver;
*/

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {
	
	public ExtentSparkReporter sparkReporter;
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	
	public void onStart(ITestContext testContext)
	{
		/*
		 SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss");
		 Date dt = new Date();
		 String currendatetimestamp = df.format(dt);
		 */
		
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.hh.mm.ss").format(new Date());  //time stamp
		
		repName = "Test-Report-" + timeStamp + ".html";
		sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName); //specify location of report
		
		sparkReporter.config().setDocumentTitle("OpenCart Automation Report"); //title of report
		sparkReporter.config().setReportName("OpenCart Functional Testing"); //name of the report
		sparkReporter.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Apllication", "opencart");
		extent.setSystemInfo("Module","Admin");
		extent.setSystemInfo("sub Module","Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");
		
		String os = testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("Operating System", os);
		
		String browser = testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Broser", browser);
		
		List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty())
		{
			extent.setSystemInfo("Groups", includedGroups.toString());
			
		}
		
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test = extent.createTest(result.getClass().getName());
		test.assignCategory((result.getMethod().getGroups()));
		//to display groups in report
		test.log(Status.PASS,result.getName()+"get successfully executed");
	}
	
	public void onTestFailure(ITestResult result)
	{
		test = extent.createTest(result.getClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL,result.getName()+ "got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		try
		{
			String imgPath = new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}
		catch (Exception e1) //catch (IOException e1)
		{
			e1.printStackTrace();
		}
	}
	
	public void onTestSkipped( ITestResult result)
	{
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName()+" got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	}

	public void onFinish(ITestContext TestContext)
	{
		extent.flush();
		String pathOfExtentReport = System.getProperty("user.dir"+"\\reports\\"+repName);
		File extentReport = new File(pathOfExtentReport);
		
		try
		{
			Desktop.getDesktop().browse(extentReport.toURI());;
			
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
		
		/*
		try
		{
			URL url = new URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);
			
			//Create the email message
			ImageHtmlEmail email = new ImageHtmlEmail();
			
			email.serHostName("smpt.googlemail.com");
			email.setSmartPorts(465);
			email.setAuthenticator(newDefaultAuthenticator("pavanoltraining@gmail.com","password"));
			email.setSSLOnConnect(true);
			
			email.setFrom("pavanoltraining@gmail.com");
			//sender
			email.setSubject("Test Results");
			email.serMsg("Please find attached reort....");
			
			email.addTo("pavankumar.busyqa@gmail.com"); //reciever
			email.attach(url, "extent report..."); //send the email
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		*/
	
	}
}
