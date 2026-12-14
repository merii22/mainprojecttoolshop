package basepkg;


import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class reportclass {

    public static WebDriver driver;
    public static ExtentSparkReporter reporter;
    public static ExtentReports extent;
    public static ExtentTest test;

    public static ExtentReports repo()
    {
        String reportFolder = System.getProperty("user.dir") + "/Reports";

        new File(reportFolder).mkdirs();

        reporter = new ExtentSparkReporter(
            reportFolder + "/toolshop.html"
        );

        reporter.config().setDocumentTitle("Toolshop Report");
        reporter.config().setReportName("Functional Test");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();

        extent.attachReporter(reporter);

        extent.setSystemInfo("hostname", "localhost");
        extent.setSystemInfo("os", "Windows 11");
        extent.setSystemInfo("tester name", "Merin");
        extent.setSystemInfo("browser name", "Chrome");

        return extent;
    }

    public static String screenshotMethod(
        WebDriver driver, String screenshotname
    ) throws IOException
    {
        String folderPath = System.getProperty("user.dir") + "/Reports";

        File folder = new File(folderPath);

        if (!folder.exists())
        {
            folder.mkdirs();
        }

        File src = ((TakesScreenshot)driver)
            .getScreenshotAs(OutputType.FILE);

        String destination = folderPath + "/" + screenshotname + ".png";

        FileHandler.copy(src, new File(destination));

        return destination;
    }

    @AfterMethod
    public void browserclose(ITestResult result) throws IOException
    {
        if (result.getStatus() == ITestResult.FAILURE)
        {
            test.log(Status.FAIL, "Test case failed: " + result.getName());

            test.log(Status.FAIL, result.getThrowable());
        }

        else if (result.getStatus() == ITestResult.SKIP)
        {
            test.log(Status.SKIP, "Test case skipped: " + result.getName());
        }

        else if (result.getStatus() == ITestResult.SUCCESS)
        {
            test.log(Status.PASS, "Test case passed: " + result.getName());
        }

        if (extent != null)
        {
            extent.flush();
        }
    }

    @AfterSuite
    public void flushreport()
    {
        if (extent != null)
        {
            extent.flush();
        }
    }
}

