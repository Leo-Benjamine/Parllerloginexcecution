package Testpage;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Setup.Testcomponent.BaseTest;
import Setup.Testcomponent.Retry;

public class ParllerLoginTest2 extends BaseTest {
	@Test(dataProvider = "loginData",retryAnalyzer=Retry.class)
	public void Loginaccount(String username, String password) {
		System.out.println("Test Thread ID: " + Thread.currentThread().getId());
		
	lpage.login(username, password);
	lpage.Isloginbuttionclickable(getDriver());
	lpage.HomeUrl();
	
	}
	@DataProvider(name = "loginData", parallel = true)
    public Object[][] getLoginData() {

        return new Object[][] {
            { "automationcreate@berijam.com", "Welcome@123" },
            { "Text23@berijam.com", "Test123$" },
           // { "automationcreate3@berijam.com", "Welcome@123" }
            
            
        };
        
    }
	
}
