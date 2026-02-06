package Setup.Testcomponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import Apppage.Loginpage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    protected Loginpage lpage;
    
    public WebDriver getDriver() {
        return driver.get();
    }
    @Parameters("browser")
	public WebDriver intialzerDriver() throws IOException {
		Properties prop =new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//Sample//resources//Global.properties");
		prop.load(fis);
		String browser= prop.getProperty("browser");
		 WebDriver wd;
		if(browser.equalsIgnoreCase("chrome")) {
		WebDriverManager.chromiumdriver().setup();
		wd= new ChromeDriver();
		}else if (browser.equalsIgnoreCase("Firefox")) {
			WebDriverManager.firefoxdriver().setup();
			wd= new FirefoxDriver();	
		}else if(browser.equalsIgnoreCase("edge")){
			WebDriverManager.edgedriver().setup();
			wd= new EdgeDriver();
		}else{
			throw new RuntimeException("Browser not support");
			}
		 driver.set(wd);
		getDriver().manage().window().maximize();
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		getDriver().get("https://gcp-app.apptivo.net/app/login.jsp");
		return getDriver();
		}
	@BeforeMethod(alwaysRun = true)
	public void lanchapplication() throws IOException {
		intialzerDriver();
		lpage= new Loginpage(getDriver());
		
		 
		
	}
	@AfterMethod(alwaysRun = true)	
	public void down() {
		if (getDriver() != null) {
			getDriver().quit();
			driver.remove();
	    }
	}
public String getScreenshot(String testCaseName) throws IOException {
	
	TakesScreenshot ts =(TakesScreenshot) getDriver();
	File source =ts.getScreenshotAs(OutputType.FILE);
	File file= new File(System.getProperty("user.dir")+"//report//"+ testCaseName+".png");
	FileUtils.copyFile(source, file);
	return System.getProperty("user.dir")+"//report"+ testCaseName+".png";
	
	
	
}
	
}
