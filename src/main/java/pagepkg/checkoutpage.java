package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class checkoutpage {
	
	WebDriver driver;
	WebDriverWait wait;
	
    @FindBy(xpath = "/html/body/app-root/div[2]/app-overview/div[3]/div[2]/div[1]/a[1]/div[2]")
	public WebElement prd;
    
	@FindBy(xpath = "//*[@id=\"btn-add-to-cart\"]")
	public WebElement addcart;
	
	@FindBy(xpath = "//*[@id=\"navbarSupportedContent\"]/ul/li[5]/a/fa-icon")
	public WebElement carticon;
    
	@FindBy(xpath = "/html/body/app-root/div[2]/app-checkout/aw-wizard/div/aw-wizard-step[1]/app-cart/div/div/button[2]")
    public WebElement checkoutbutton1;
	
	@FindBy(xpath = "/html/body/app-root/div[2]/app-checkout/aw-wizard/div/aw-wizard-step[2]/app-login/div/div/div/div/div[1]/ul/li[2]/a")
	public WebElement guestmode;
	
	@FindBy(xpath = "/html/body/app-root/div[2]/app-checkout/aw-wizard/div/aw-wizard-step[1]/app-cart/div/div/button[1]")
	public WebElement continueshopping;
	
	@FindBy(xpath = "//*[@id=\"guest-email\"]")
	public WebElement gustmail;
	
	@FindBy(xpath = "//*[@id=\"guest-first-name\"]")
	public WebElement gustfirstname;
	
	@FindBy(xpath = "//*[@id=\"guest-last-name\"]")
	public WebElement gustlastname;
	
	@FindBy(xpath = "//*[@id=\"guest-tab\"]/form/div[4]/input")
	public WebElement continuebtn;
	
	@FindBy(xpath = "/html/body/app-root/div[2]/app-checkout/aw-wizard/div/aw-wizard-step[2]/app-login/div/div/div/div/button")
    public WebElement proceedtbutton;
	
	@FindBy(xpath = "//*[@id=\"country\"]")
	public WebElement countrydropdwn;
	
	@FindBy(xpath = "//*[@id=\"postal_code\"]")
	public WebElement postalcode;
	
	@FindBy(xpath = "//*[@id=\"house_number\"]")
	public WebElement housenumber;
	

	@FindBy(xpath = "/html/body/app-root/div[2]/app-checkout/aw-wizard/div/aw-wizard-step[3]/app-address/div/div/div/div")
	public WebElement proceedbtn2;
	
	public checkoutpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	public void carte(String emailgust, String firstnamee, String lastname) throws InterruptedException
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.elementToBeClickable(prd)).click();

	    wait.until(ExpectedConditions.elementToBeClickable(addcart)).click();

	    wait.until(ExpectedConditions.elementToBeClickable(carticon)).click();

	    wait.until(ExpectedConditions.elementToBeClickable(checkoutbutton1)).click();

	    wait.until(ExpectedConditions.elementToBeClickable(guestmode)).click();

	    gustmail.sendKeys(emailgust);
	    gustfirstname.sendKeys(firstnamee);
	    gustlastname.sendKeys(lastname);

	    continuebtn.click();
	}
	    public void proceed()
	    {

	    proceedtbutton.click();
	}

	public void countrydpdwn()
	{
		Select s=new Select(countrydropdwn);
		s.selectByValue("IN");
		
	}
	public void address(String postcodee,String housenum)
	{
		 postalcode.sendKeys(postcodee);
		 housenumber.sendKeys(housenum);
		 proceedbtn2.click();
		 
	}
}



