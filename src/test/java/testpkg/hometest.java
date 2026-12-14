package testpkg;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import basepkg.baseclass;
import basepkg.reportclass;
import net.bytebuddy.build.Plugin.Engine.Dispatcher.ForParallelTransformation.WithThrowawayExecutorService;
import pagepkg.homepage;

public class hometest extends baseclass {

    ExtentTest test;

    @Test(priority=1)
    public void titleverification() throws IOException 
    {
        test = reportclass.extent.createTest("Homepage Title Verification Test");
        homepage hp = new homepage(driver);
        String title = hp.titleverification();
        if(title.contains("Toolshop"))
        {
            test.pass("Homepage title is correct");

        }
        else {
            String screenshotName = "TitleFailed";
            String path = reportclass.screenshotMethod(driver, screenshotName);
            test.addScreenCaptureFromPath(path);
            test.fail("Homepage title is incorrect");
            Assert.fail("Title verification failed");
        }
    }


    @Test(priority=2)
    public void logoverification() throws IOException 
    {
        test = reportclass.extent.createTest("Homepage Logo Verification Test");
        homepage hp = new homepage(driver);
        boolean logo = hp.logoverification();
        if(logo == true)
        {
            test.pass("Logo is displayed");

        }
        else
        {
            String screenshotName = "LogoFailed";
            String path = reportclass.screenshotMethod(driver, screenshotName);
            test.addScreenCaptureFromPath(path);
            test.fail("Logo is not displayed");
            Assert.fail("Logo verification failed");
        }
    }


    @Test(priority=3)
    public void searchtest() throws IOException
    {

        test = reportclass.extent.createTest("Search Functionality Test");
        homepage hp = new homepage(driver);
        hp.searchverify();
        String currentUrl = driver.getCurrentUrl();
        if(currentUrl.contains("practicesoftwaretesting"))
        {

            test.pass("Search functionality is working");

        }
        else 
        {

            String screenshotName = "SearchFailed";
            String path = reportclass.screenshotMethod(driver, screenshotName);
            test.addScreenCaptureFromPath(path);
            test.fail("Search functionality is not working");
            Assert.fail("Search test failed");
        }
    }


    @Test(priority=4)
    public void categorytest() throws IOException 
    {

        test = reportclass.extent.createTest("Category Dropdown Test");
        homepage hp = new homepage(driver);
        hp.categorydropdwn();
        if(hp.category.isDisplayed()) 
        {
            test.pass("Category dropdown button is displayed");

        }
        else 
        {
            String screenshotName = "CategoryFailed";
            String path = reportclass.screenshotMethod(driver, screenshotName);
            test.addScreenCaptureFromPath(path);
            test.fail("Category dropdown is not displayed");
            Assert.fail("Category test failed");
        }
    }


    @Test(priority=5)
    public void signinnavigationtest() throws IOException, InterruptedException
    {
        test = reportclass.extent.createTest("Sign In Navigation Test");
        homepage hp = new homepage(driver);
        hp.signinverify();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(driver.getCurrentUrl())));
        String currentUrl = driver.getCurrentUrl();
        if(currentUrl.contains("auth/login"))
        {
            test.pass("Sign in navigation successful");

        }
        else
        {
            String screenshotName = "SigninFailed";
            String path = reportclass.screenshotMethod(driver, screenshotName);
            test.addScreenCaptureFromPath(path);
            test.fail("Sign in navigation failed");
            Assert.fail("Sign in test failed");
        }
    }
    
}

