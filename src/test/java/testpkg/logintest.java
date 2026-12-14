package testpkg;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basepkg.baseclass;
import basepkg.reportclass;
import pagepkg.homepage;
import pagepkg.loginpage;
import pagepkg.registerpage;
import excelutility.utility;

public class logintest extends baseclass{

	loginpage log;
	
	registerpage reg;
	
	String email="merinsebu34@gmail.com";
	String pass="Saramma@9846";
	
	@Test(priority=1)
	public void regbeforelogin() throws InterruptedException, IOException
	{
		 driver.get("https://practicesoftwaretesting.com/");
		 test = extent.createTest("Registration Before Login");
		 
	        reg = new registerpage(driver);
	        reg.registervalues("Merin", "Sebastian");
	        reg.dateofbirth("2004-03-22");
	        reg.countrydropdown();
	        reg.placedtls("691305", "46", "9898567823");
	        reg.emailid(email, pass);

	        reg.regbtn();

	        Thread.sleep(4000);
	if (!driver.getCurrentUrl().contains("/auth/register")) {

	            test.pass("Registration completed successfully");

	        }
	else
	        {
	            String path = reportclass.screenshotMethod( driver, "RegistrationFailed");
	            test.addScreenCaptureFromPath(path);
	            test.fail("Registration failed");
	            Assert.fail("Registration verification failed");
	        }
	    }
		 


	@DataProvider(name="loginData")
	 public Object[][] getData() throws Exception {
	  
	  String path="C:\\Users\\jerin\\OneDrive\\Desktop\\selenium automation\\toolshopdatas.xlsx";
	  return excelutility.utility.getTestData(path, "Sheet1");
	 }
	
	@Test(priority=2,dependsOnMethods = "regbeforelogin",dataProvider =  "loginData")
	public void loginverification(String mail, String passwordee)
	        throws InterruptedException, IOException
	{
	    driver.get("https://practicesoftwaretesting.com/");

	    test = extent.createTest("Login Test - " + mail);

	    log = new loginpage(driver);

	    log.loginverify(mail, passwordee);
        Thread.sleep(3000);
	    System.out.println("Executed for: " + mail);

	    String currentUrl = driver.getCurrentUrl();

	    if(currentUrl.equals("https://practicesoftwaretesting.com/account"))
	    {
	        test.pass("Login successful for: " + mail);
	    }

	    else
	    {
	        String screenshotName = "LoginFailed_" + mail + "_" + System.currentTimeMillis();
	        String screenshotPath=reportclass.screenshotMethod(driver, screenshotName);
	        test.addScreenCaptureFromPath(screenshotPath);
	        test.fail("Login failed for: " + mail);
	    }
	}
	
	@Test(priority = 3)
	public void emptylogin() throws IOException, InterruptedException
	{
	    driver.get("https://practicesoftwaretesting.com/");
	    test = extent.createTest("Empty Email and Password Test");
	    log = new loginpage(driver);
	    log.loginverify("", "");
	    Thread.sleep(3000);
	    if(!driver.getCurrentUrl().contains("/account"))
	    {

	        test.pass("Login prevented with empty credentials");

	    }
	    else
	    {
	        String path = reportclass.screenshotMethod(driver, "EmptyLogin");
	        test.addScreenCaptureFromPath(path);
	        test.fail("Defect: Login accepted empty credentials");
	        Assert.fail("Empty login verification failed");
	    }
	}
	@Test(priority = 4)
	public void emptypassword() throws IOException, InterruptedException 
	{
	    driver.get("https://practicesoftwaretesting.com/");
	    test = extent.createTest("Empty Password Test");
	    log = new loginpage(driver);
	    log.loginverify(email, "");
	    Thread.sleep(3000);
	    if(!driver.getCurrentUrl().contains("/account")) 
	    {
	        test.pass("Login prevented with empty password");

	    }
	    else 
	    {
	        String path = reportclass.screenshotMethod(driver, "EmptyPassword");
	        test.addScreenCaptureFromPath(path);
	        test.fail("Defect: Login accepted empty password");
	        Assert.fail("Empty password verification failed");
	    }
	}
	@Test(priority = 5)
	public void emptyemail() throws IOException, InterruptedException 
	{
	    driver.get("https://practicesoftwaretesting.com/");
	    test = extent.createTest("Empty Email Test");
	    log = new loginpage(driver);
	    log.loginverify("", pass);
	    Thread.sleep(3000);
	    if(!driver.getCurrentUrl().contains("/account")) 
	    {

	        test.pass("Login prevented with empty email");

	    } 
	    else
	    {
	        String path = reportclass.screenshotMethod(driver, "EmptyEmail");
	        test.addScreenCaptureFromPath(path);
	        test.fail("Defect: Login accepted empty email");
	        Assert.fail("Empty email verification failed");
	    }
	}


}
