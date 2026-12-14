package pagepkg;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import net.bytebuddy.asm.Advice.Enter;

public class homepage {
	
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"Layer_1\"]")
	public WebElement logo;
	
	@FindBy(id = "search-query")
	public WebElement search;
	
	@FindBy(xpath = "//*[@id=\"filters\"]/form[2]/div/button[2]")
	public WebElement searchbtn;
	
	@FindBy(xpath = "//*[@id=\"navbarSupportedContent\"]/ul/li[2]/button")
	public WebElement category;
	
	@FindBy(xpath = "//*[@id=\"navbarSupportedContent\"]/ul/li[4]/a")
	public WebElement signinbtn;
	
	
	public homepage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public String titleverification()
	{
		return driver.getTitle();
	}
	public boolean logoverification()
	{
		return logo.isDisplayed();
	}
	public void searchverify()
	{
		search.click();
		search.sendKeys("hammer");
		searchbtn.click();
		
	}
	public void categorydropdwn()
	{
		category.click();
	}
	public void signinverify() throws InterruptedException
	{
		Thread.sleep(3000);
		signinbtn.click();
	}

}
