package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class registerpage {
	
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"navbarSupportedContent\"]/ul/li[4]/a")
	 public WebElement signinbtn;
	
	@FindBy(xpath = "/html/body/app-root/div[2]/app-login/div/div/div/div[3]/p/a[1]")
	public WebElement newaccount;
	
	@FindBy(xpath = "//*[@id=\"first_name\"]")
	public WebElement firstname;
	
	@FindBy(xpath = "//*[@id=\"last_name\"]")
	public WebElement lastname;
	
	@FindBy(xpath = "//*[@id=\"dob\"]")
	public WebElement dob;
	
	@FindBy(xpath = "//*[@id=\"country\"]")
	public WebElement country;
	
	@FindBy(xpath = "//*[@id=\"postal_code\"]")
	public WebElement postalcode;
	
	@FindBy(xpath = "//*[@id=\"house_number\"]")
	public WebElement houseno;
	
	@FindBy(xpath = "//*[@id=\"street\"]")
	public WebElement street;
	
	@FindBy(xpath = "//*[@id=\"city\"]")
	public WebElement city;
	
	@FindBy(xpath = "//*[@id=\"state\"]")
	public WebElement state;
	
	@FindBy(xpath = "//*[@id=\"phone\"]")
	public WebElement phno;
	
	@FindBy(xpath = "//*[@id=\"email\"]")
	public WebElement email;
	
	@FindBy(xpath = "//*[@id=\"password\"]")
	public WebElement password;
	
	@FindBy(xpath = "/html/body/app-root/div[2]/app-register/div/div/div/form/div/button")
	public WebElement registerbtn;
	
	
	public registerpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	public void registervalues(String fname,String lname)
	{
		signinbtn.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(newaccount));
	    
		newaccount.click();
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
	
	}
	public void dateofbirth(String date)
	{
		dob.sendKeys(date);
	}
	
	public void countrydropdown()
	{
	Select s=new Select(country);
	s.selectByValue("IN");
	}
	
	public void placedtls(String postcode,String housenum,String phonenum)
	
	{
		postalcode.sendKeys(postcode);
		houseno.sendKeys(housenum);
		
		phno.sendKeys(phonenum);
	}
	
	public void emailid(String emaill,String passworde)
	{
		email.sendKeys(emaill);
		password.sendKeys(passworde);
		
	}
	public void regbtn()
	{
		registerbtn.click();
	}
		
		
		
		
}
		
		
		
		
		