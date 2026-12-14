package testpkg;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import basepkg.baseclass;
import basepkg.reportclass;
import pagepkg.registerpage;

public class registertest extends baseclass {
	
	registerpage reg;
	
	@BeforeClass
	public void setuppages()
	{
		reg=new registerpage(driver);
	}
	
	@Test(priority = 1)
	public void firstnameverify() throws IOException,InterruptedException
	{
		 driver.get("https://practicesoftwaretesting.com/");
		  test = extent.createTest("Numeric In FirstName Test");
		  reg. registervalues("12345","sebu");
		  reg.dateofbirth("2004-03-22");
		  reg.countrydropdown();
		  reg.placedtls("691305", "46","9898567823");
		  reg.emailid("meripuurs@gmail.com","Meri@9846");
		 
		  reg.regbtn();
		  Thread.sleep(4000);
		  
		  if (driver.getCurrentUrl().contains("/auth/register")) {
			   test.pass("FirstName validation successful");
			  } 
		  else 
		  {
			  String screenshotName = "firstname failed";
	          String path = reportclass.screenshotMethod(driver, screenshotName);
              test.addScreenCaptureFromPath(path);
	          test.fail("Defect: FirstName accepts numerics");
	          Assert.fail("firstname verification failed");
			  }
			 }
	@Test(priority = 2)
	public void lastnameverify() throws IOException,InterruptedException
	{
		 driver.get("https://practicesoftwaretesting.com/");
		  test = extent.createTest("Numeric In lastName Test");
		  reg. registervalues("merin","123");
		  reg.dateofbirth("2004-03-22");
		  reg.countrydropdown();
		  reg.placedtls("691305", "47","9898567823");
		  reg.emailid("merioer@gmail.com","Meri@9846");
		  Thread.sleep(3000);
		  reg.regbtn();
		  Thread.sleep(4000);
		  
		  if (driver.getCurrentUrl().contains("/auth/register"))
		  {
			  
			   test.pass("lastName validation successful");
			  } 
		  else 
		  {
			  String screenshotName = "lastname failed";
	          String path = reportclass.screenshotMethod(driver, screenshotName);
              test.addScreenCaptureFromPath(path);
	          test.fail("Defect: lastName accepts numerics");
	          Assert.fail("lastname verification failed");
			  }
			 }
	@Test(priority = 3)
	public void specialcharinfirstname() throws IOException,InterruptedException
	{
		 driver.get("https://practicesoftwaretesting.com/");
		  test = extent.createTest("specialchar In FirstName Test");
		  reg. registervalues("*&#$%","sebu");
		  reg.dateofbirth("2004-03-22");
		  reg.countrydropdown();
		  reg.placedtls("691305", "46","9898567823");
		  reg.emailid("meripiirs@gmail.com","Meri@9846");
		  Thread.sleep(3000);
		  reg.regbtn();
		  Thread.sleep(4000);
		  
		  if (driver.getCurrentUrl().contains("/auth/register")) {
			   test.pass("specialchar validation in firstname successful");
			  } 
		  else 
		  {
			  String screenshotName = "firstname with specialchar";
	          String path = reportclass.screenshotMethod(driver, screenshotName);
              test.addScreenCaptureFromPath(path);
	          test.fail("Defect:firstname accepts specialchar");
	          Assert.fail("specialchar verification failed");
			  }
			 }
	@Test(priority = 4)
	public void specialcharinlastname() throws IOException,InterruptedException
	{
		 driver.get("https://practicesoftwaretesting.com/");
		  test = extent.createTest("specialchar In lastName Test");
		  reg. registervalues("merii","se$%&*");
		  reg.dateofbirth("2004-03-22");
		  reg.countrydropdown();
		  reg.placedtls("691305", "46","9898567823");
		  reg.emailid("meripiijjs@gmail.com","Meri@9846");
		  Thread.sleep(3000);
		  reg.regbtn();
		  Thread.sleep(4000);
		  
		  if (driver.getCurrentUrl().contains("/auth/register")) {
			   test.pass("specialchar validation in lastname successful");
			  } 
		  else 
		  {
			  String screenshotName = "lastname with specialchar";
	          String path = reportclass.screenshotMethod(driver, screenshotName);
              test.addScreenCaptureFromPath(path);
	          test.fail("Defect:specialchar accepts  in lastname");
	          Assert.fail("specialchar verification in lastname failed");
			  }
			 }
	@Test(priority = 5)
	public void alphabetsinpostcode() throws IOException,InterruptedException
	{
		 driver.get("https://practicesoftwaretesting.com/");
		  test = extent.createTest("Alphabet In Postal Code Test");
		  reg. registervalues("merii","sebu");
		  reg.dateofbirth("2004-03-22");
		  reg.countrydropdown();
		  reg.placedtls("abcdef", "46","9898567823");
		  reg.emailid("meripttrr@gmail.com","Meri@9846");
		  Thread.sleep(3000);
		  reg.regbtn();
		  Thread.sleep(4000);
		  
		  if (driver.getCurrentUrl().contains("/auth/register")) {
			   test.pass("alphabet in postal code validation successful");
			  } 
		  else 
		  {
			  String screenshotName = "alphabets in postcode ";
	          String path = reportclass.screenshotMethod(driver, screenshotName);
              test.addScreenCaptureFromPath(path);
	          test.fail("alphabet in postal code failed" );
	          Assert.fail("alphabet in postal code  failed");
			  }
			 }
	
	@Test(priority = 6)
	public void housenumberverification() throws IOException,InterruptedException
	{
		 driver.get("https://practicesoftwaretesting.com/");
		  test = extent.createTest("specialchar in houseno test");
		  reg. registervalues("merii","sebu");
		  reg.dateofbirth("2004-03-22");
		  reg.countrydropdown();
		  reg.placedtls("691305", "*&$%","9898567823");
		  reg.emailid("meripq6678s@gmail.com","Meri@9846");
		  Thread.sleep(3000);
		  reg.regbtn();
		  Thread.sleep(4000);
		  
		  if (driver.getCurrentUrl().contains("/auth/register")) {
			   test.pass("alphabet in postal code validation successful");
			  } 
		  else 
		  {
			  String screenshotName = "specialchar in houseno";
	          String path = reportclass.screenshotMethod(driver, screenshotName);
              test.addScreenCaptureFromPath(path);
	          test.fail("specialchar in houseno failed" );
	          Assert.fail("specialchar in housenoe  failed");
			  }
			 }
	
	@Test(priority = 7)
	public void emailformatverification() throws IOException,InterruptedException
	{
		 driver.get("https://practicesoftwaretesting.com/");
		  test = extent.createTest("email format test");
		  reg. registervalues("merii","sebu");
		  reg.dateofbirth("2004-03-22");
		  reg.countrydropdown();
		  reg.placedtls("691305", "46","9898567823");
		  reg.emailid("meri345sgmail.com","Meri@9846");
		  Thread.sleep(3000);
		  reg.regbtn();
		  Thread.sleep(3000);
		  
		  if (driver.getCurrentUrl().contains("/auth/register"))
		  {
			   test.pass("alphabet in postal code validation successful");
			  } 
		  else 
		  {
			  String screenshotName = "invalid email format";
	          String path = reportclass.screenshotMethod(driver, screenshotName);
              test.addScreenCaptureFromPath(path);
	          test.fail("email format failed" );
	          Assert.fail("invalid email format  failed");
			  }
			 }
	@Test(priority = 8)
	public void registerverify() throws IOException,InterruptedException
	{
		 driver.get("https://practicesoftwaretesting.com/");
		  test = extent.createTest("registration with valid credential Test");
		  reg. registervalues("merii","sebu");
		  reg.dateofbirth("2004-03-22");
		  reg.countrydropdown();
		  reg.placedtls("691305", "46","9898567823");
		  reg.emailid("saramma564@gmail.com","Meri@9846");
		  reg.regbtn();
		  Thread.sleep(3000);
		  
		  if (driver.getCurrentUrl().contains("/auth/register")) {
			   test.pass("registration successful");
			  } 
		  else 
		  {
			  String screenshotName = "registration failed";
	          String path = reportclass.screenshotMethod(driver, screenshotName);
              test.addScreenCaptureFromPath(path);
	          test.fail("invalid credentials");
	          Assert.fail("registration failed");
			  }
			 }
}
