package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class loginpage {

    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//*[@id='navbarSupportedContent']/ul/li[4]/a")
    public WebElement signin;

    @FindBy(id = "email")
    public WebElement username;

    @FindBy(id = "password")
    public WebElement password;

    @FindBy(xpath = "/html/body/app-root/div[2]/app-login/div/div/div/form/div[3]/input")
    public WebElement loginbtn;

    public loginpage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void loginverify(String user, String pass) {

        wait.until(ExpectedConditions.elementToBeClickable(signin)).click();

        wait.until(ExpectedConditions.visibilityOf(username)).sendKeys(user);

        wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(pass);

        wait.until(ExpectedConditions.elementToBeClickable(loginbtn)).click();
    }
}

