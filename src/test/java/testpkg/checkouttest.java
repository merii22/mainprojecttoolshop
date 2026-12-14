package testpkg;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import basepkg.baseclass;
import basepkg.reportclass;
import pagepkg.checkoutpage;
import pagepkg.loginpage;
import pagepkg.productpage;

public class checkouttest extends baseclass {
	 loginpage log;
	 productpage prod;
	 checkoutpage check;
	 
	 @BeforeMethod
	    public void setupPages() {
	        log = new loginpage(driver);
	        prod = new productpage(driver);
	        check = new checkoutpage(driver);
	    }

	    @Test(priority = 1)
	    public void carticonclick() throws IOException, InterruptedException 
	    {
	    
	        test = extent.createTest("Cart Icon Validation Test");
	       
	        check.carte("merin123@gmail.com","sara","sebu");
	        check.proceed();
	        check.countrydpdwn();
	        check.address("691308", "47");

	        String crturl = driver.getCurrentUrl();
	        if (crturl.equals("https://practicesoftwaretesting.com/checkout")) {
	            test.pass("Cart icon clicked successfully");
	        } else
	        {
	            String screenshotname = "Cart Icon";
	           String path= reportclass.screenshotMethod(driver, screenshotname);
	            test.addScreenCaptureFromPath(path) ;
	            test.fail("Failed in clicking cart icon");
	            Assert.fail("Failed in clicking cart icon");
	        }
	    }
	    @Test(priority = 2)
	    public void checkoutbuttonverification() throws IOException, InterruptedException 
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Checkout Button Verification Test");
	        check.prd.click();
	        Thread.sleep(2000);
	        check.addcart.click();
	        check.carticon.click();
	        Thread.sleep(2000);
	        check.checkoutbutton1.click();
	        Thread.sleep(2000);
	        if(driver.getCurrentUrl().contains("/checkout")) 
	        {
	            test.pass("Checkout button verification successful");

	        } else 
	        {
	            String path = reportclass.screenshotMethod(driver, "CheckoutButton");
	            test.addScreenCaptureFromPath(path);
	            test.fail("Defect: Checkout button not working");
	            Assert.fail("Checkout button verification failed");
	        }
	    }

	    @Test(priority = 3)
	    public void guestmodeverification() throws IOException, InterruptedException
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Guest Mode Verification Test");
	        check.prd.click();
	        Thread.sleep(2000);
	        check.addcart.click();
	        check.carticon.click();
	        Thread.sleep(2000);
	        check.checkoutbutton1.click();
	        check.guestmode.click();

	        Thread.sleep(2000);

	        if(driver.getCurrentUrl().contains("/checkout"))
	        {
	            test.pass("Guest mode verification successful");

	        } else 
	        {
	            String path = reportclass.screenshotMethod(driver, "GuestMode");
	            test.addScreenCaptureFromPath(path);
	            test.fail("Defect: Guest mode not working");
	            Assert.fail("Guest mode verification failed");
	        }
	    }

	    @Test(priority = 4)
	    public void guestdetailsverification() throws IOException, InterruptedException 
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Guest Details Verification Test");
	        check.carte("merin123@gmail.com", "sara", "sebu");
	        check.proceed();
	        Thread.sleep(2000);
	        if(driver.getCurrentUrl().contains("/checkout"))
	        {
	            test.pass("Guest details submitted successfully");
	        } else 
	        {
	            String path = reportclass.screenshotMethod(driver, "GuestDetails");
	            test.addScreenCaptureFromPath(path);
	            test.fail("Defect: Guest details submission failed");
	            Assert.fail("Guest details verification failed");
	        }
	    }

	    @Test(priority = 5)
	    public void countrydropdownverification() throws IOException, InterruptedException 
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Country Dropdown Verification Test");
	        check.carte("merin123@gmail.com", "sara", "sebu");
	        check.proceed();
	        check.countrydpdwn();
	        Thread.sleep(2000);

	        if(driver.getCurrentUrl().contains("/checkout"))
	        {
	            test.pass("Country dropdown verification successful");
	        } else 
	        {
	            String path = reportclass.screenshotMethod(driver, "CountryDropdown");
	            test.addScreenCaptureFromPath(path);
	            test.fail("Defect: Country dropdown not working");
	            Assert.fail("Country dropdown verification failed");
	        }
	    }

	    @Test(priority = 6)
	    public void addressverification() throws IOException, InterruptedException
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Address Verification Test");
	        check.carte("merin123@gmail.com", "sara", "sebu");
	        check.proceed();
	        check.countrydpdwn();
	        check.address("691308", "47");
	        Thread.sleep(2000);

	        if(driver.getCurrentUrl().contains("/checkout"))
	        {
	            test.pass("Address verification successful");
	        } else
	        {
	            String path = reportclass.screenshotMethod(driver, "Address");
	            test.addScreenCaptureFromPath(path);
	            test.fail("Defect: Address submission failed");
	            Assert.fail("Address verification failed");
	        }
	    }

	    @Test(priority = 7)
	    public void incorrectemailverification() throws IOException, InterruptedException
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Incorrect Email Verification Test");
	        check.prd.click();
	        Thread.sleep(2000);
	        check.addcart.click();
	        Thread.sleep(4000);
	        check.carticon.click();
	        Thread.sleep(2000);
	        check.checkoutbutton1.click();
	        check.guestmode.click();

	        check.gustmail.sendKeys("merin123gmail.com");
	        check.gustfirstname.sendKeys("sara");
	        check.gustlastname.sendKeys("sebu");

	        check.continuebtn.click();

	        Thread.sleep(2000);

	        if(driver.getCurrentUrl().contains("/checkout"))
	        {
	            test.pass("Incorrect email validation successful");

	        } else 
	        {
	            String path = reportclass.screenshotMethod(driver, "IncorrectEmail");
	            test.addScreenCaptureFromPath(path);
	            test.fail("Defect: Incorrect email accepted");
	            Assert.fail("Incorrect email verification failed");
	        }
	    }
	    @Test(priority = 8)
	    public void numberinfirstname() throws IOException, InterruptedException
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Number In First Name Test");

	        check.carte("merin123@gmail.com", "34123", "sebu");

	        Thread.sleep(2000);

	        if(driver.findElements(By.id("guest-first-name")).size() > 0)
	        {
	            test.pass("First name rejects numbers");
	        }
	        else
	        {
	            String path = reportclass.screenshotMethod(driver, "NumberFirstName");
	            test.addScreenCaptureFromPath(path);
	            test.fail("First name accepts numbers");
	            Assert.fail("First name accepts numbers");
	        }
	    }
	    @Test(priority = 9)
	    public void specialcharinfirstname() throws IOException, InterruptedException
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Special Character In First Name Test");

	        check.carte("merin123@gmail.com", "sa@#ra", "sebu");

	        Thread.sleep(2000);

	        if(driver.findElements(By.id("guest-first-name")).size() > 0)
	        {
	            test.pass("First name rejects special characters");
	        }
	        else
	        {
	            String path = reportclass.screenshotMethod(driver, "SpecialFirstName");
	            test.addScreenCaptureFromPath(path);
	            test.fail("First name accepts special characters");
	            Assert.fail("First name accepts special characters");
	        }
	    }
	    @Test(priority = 10)
	    public void numberinlastname() throws IOException, InterruptedException
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Number In Last Name Test");

	        check.carte("merin123@gmail.com", "sara", "123");

	        Thread.sleep(2000);

	        if(driver.findElements(By.id("guest-last-name")).size() > 0)
	        {
	            test.pass("Last name rejects numbers");
	        }
	        else
	        {
	            String path = reportclass.screenshotMethod(driver, "NumberLastName");
	            test.addScreenCaptureFromPath(path);
	            test.fail("Last name accepts numbers");
	            Assert.fail("Last name accepts numbers");
	        }
	    }
	    @Test(priority = 11)
	    public void specialcharinlastname() throws IOException, InterruptedException
	    {
	        driver.get("https://practicesoftwaretesting.com/");
	        test = extent.createTest("Special Character In Last Name Test");

	        check.carte("merin123@gmail.com", "sara", "@#*&%");

	        Thread.sleep(2000);

	        if(driver.findElements(By.id("guest-last-name")).size() > 0)
	        {
	            test.pass("Last name rejects special characters");
	        }
	        else
	        {
	            String path = reportclass.screenshotMethod(driver, "SpecialLastName");
	            test.addScreenCaptureFromPath(path);
	            test.fail("Last name accepts special characters");
	            Assert.fail("Last name accepts special characters");
	        }
	    }
}