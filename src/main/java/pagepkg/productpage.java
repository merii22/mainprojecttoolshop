package pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class productpage {
 
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(className = "form-select")
	public WebElement dropdown;

	@FindBy(xpath = "//*[@id=\"filters\"]/fieldset[1]/div[1]/label/input")
	public WebElement checkbox1;
	
	@FindBy(xpath = "//*[@id=\"filters\"]/fieldset[1]/div[2]/label/input")
	public WebElement checkbox2;
	
	@FindBy(xpath = "//*[@id=\"filters\"]/fieldset[2]/div[1]/label/input")
	public WebElement brand;
	
	@FindBy(xpath = "//h5[@class='card-title']")
	 public List<WebElement> products;
	
	@FindBy(xpath = "//*[@data-test='product-name']")
	public WebElement productname;
	
	@FindBy(xpath = "//*[@id=\"description\"]")
	public WebElement productcontent;
	
	@FindBy(xpath = "/html/body/app-root/div[2]/app-detail/div[1]/div[2]/div[1]/span/span")
	public WebElement productprice;
	
	@FindBy(xpath = "//*[@id=\"btn-add-to-cart\"]") 
	public List<WebElement> cartbutton;
	
	@FindBy(xpath = "//*[@id=\"lblCartCount\"]")
	public WebElement cartcount;
	
	@FindBy(xpath = "//*[@id=\"navbarSupportedContent\"]/ul/li[5]/a/fa-icon/svg/path")
	public WebElement carticon;
	
	public productpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	public void dropdowne1() throws InterruptedException
	{
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(dropdown));
		
		
		Select d=new Select(dropdown);
		d.selectByVisibleText("Name(Z-A)");
	}
	public void checkbox()
	{
		checkbox1.click();
		
		brand.click();
		
	}
	
//	public void dropdowne2()
//	{
//		Select d=new Select(dropdown);
//		d.selectByVisibleText("Name(A-z)");
//		checkbox2.click();
//		brand.click();
//	}
	public void additemstocart() throws InterruptedException
	 {
	  for(WebElement cart:cartbutton)
	  {
	   Thread.sleep(2000);
	   cart.click();
	  }
	 }
	public int productselection() throws InterruptedException
	{
		int count=3;
		for(int i=0;i<count;i++)
		{
			String name=products.get(i).getText();
			products.get(i).click();
			 
			Thread.sleep(2000);
			additemstocart();
			driver.navigate().back();
			Thread.sleep(2000);
		PageFactory.initElements(driver,this);
		}
		return count;
	}
	public String getcartcount()
	 {
	  return cartcount.getText();
	 }
	public void getproductdetails()

	{   
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(productname));
		
	    System.out.println("Product Name: " + productname.getText());

	    System.out.println("Product Description: " + productcontent.getText());

	    System.out.println("Product Price: " + productprice.getText());
	}
}