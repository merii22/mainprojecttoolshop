 package testpkg;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import basepkg.baseclass;
import basepkg.reportclass;
import pagepkg.productpage;

public class producttest extends baseclass{
	
	productpage prod;
	
 @BeforeClass
 public void setup()
 {
	 prod=new productpage(driver);
	 
 }
 @Test(priority = 1)
 public void dropdownverification() throws IOException, InterruptedException {
  test = extent.createTest("DropDown Validation Test");
  prod = new productpage(driver);
  prod.dropdowne1();
  String s = prod.dropdown.getAttribute("value");
  if (s.equals("Name (Z-A)"))
  {
   test.pass("Dropdown verified");
  } 
  else 
  {
   String screenshotname = "Dropdown Handle";
   String path = reportclass.screenshotMethod(driver, screenshotname);
   test.addScreenCaptureFromPath(path);
   test.fail("dropdown not verified");
   Assert.fail("dropdown  failed");
	  }
  }
 
 @Test(priority = 2)
 public void checkboxverification() throws IOException
 {
     test = extent.createTest("Checkbox Verification Test");

     prod = new productpage(driver);

     prod.checkbox();

     boolean b1 = prod.checkbox1.isSelected();
     boolean b2 = prod.brand.isSelected();

     if(b1 == true && b2 == true)
     {
         test.pass("Both checkboxes are selected successfully");
     }
     else
     {
         String screenshotname = "Checkbox Verification";
         String path = reportclass.screenshotMethod(driver, screenshotname);

         test.addScreenCaptureFromPath(path);

         test.fail("Checkbox verification failed");

         Assert.fail("Checkbox failed");
     }
 }
 @Test(priority = 3)
 public void productselection() throws InterruptedException, IOException
 {
     test = extent.createTest("Product Selection and Add To Cart Test");

     prod = new productpage(driver);

     int expectedcount = prod.productselection();

     String count = prod.getcartcount();

     if(Integer.parseInt(count) == expectedcount)
     {
         test.pass("Products added to cart successfully");

         System.out.println("Expected count: " + expectedcount);
         System.out.println("Actual cart count: " + count);
     }
     else
     {
         String screenshotname = "Add To Cart";

         String path = reportclass.screenshotMethod(driver, screenshotname);

         test.addScreenCaptureFromPath(path);

         test.fail("Add to cart failed. Expected: "
                   + expectedcount + " Actual: " + count);

         Assert.fail("Cart count verification failed");
     }
 }

 @Test(priority = 4)
 public void productdetailstest() throws IOException
 {
     test = extent.createTest("Product Details Verification");

     prod = new productpage(driver);

    
     prod.products.get(0).click();
     prod.getproductdetails();

     String name = prod.productname.getText();
     String description = prod.productcontent.getText();
     String price = prod.productprice.getText();

     if(!name.isEmpty() && !description.isEmpty() && !price.isEmpty())
     {
         test.pass("Product name, description and price verified");
     }
     else
     {
         String screenshotname = "ProductDetails";
         String path = reportclass.screenshotMethod(driver, screenshotname);

         test.addScreenCaptureFromPath(path);
         test.fail("Product details verification failed");

         Assert.fail("Product details missing");
     }
 }

 
 }
