package Testpage;

import org.testng.annotations.Test;

import Setup.Testcomponent.BaseTest;
@Deprecated
public class LoginTest extends BaseTest {
	

	@Test
	public void Loginaccount(String username, String password) {
	lpage.login("automationcreate@berijam.com", "Welcome@123");
	lpage.Isloginbuttionclickable(getDriver());
	lpage.HomeUrl();
	}
	
	
}
