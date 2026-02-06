package Apppage;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginpage {
	
	WebDriver driver;
	public Loginpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	@FindBy(xpath = "//input[@id='login_email']")
	WebElement Usermail;

	@FindBy(xpath = "//input[@id='login_password']")
	WebElement Password;

	@FindBy(xpath = "//button[@title='Sign In']")
	WebElement Login;

	@FindBy(xpath= "//a[@class='navbar- ng-scope pull-left hmlogo']")
	WebElement Gethome;

	public void login(String email, String password) {
		Usermail.sendKeys(email);
		Password.sendKeys(password);
		//Password.clear();
		}
	public void Isloginbuttionclickable(WebDriver driver) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(Login));
			Login.click();
			System.out.println("Element Clicked sussessful");
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Element is not clicked sussessful"+e.getMessage());
		}
		//return false;
	}
	public void HomeUrl() {
		String where = Gethome.getAttribute("href");
		System.out.println("This url go to "+ where);
	}

	public void Goto() {
		driver.get("https://gcp-app.apptivo.net/app/login.jsp");
		
	}

}
