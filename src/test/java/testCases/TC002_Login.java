package testCases;

import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;

public class TC002_Login extends BaseClass {

	@Test 
	public void Login()
	{
		logger.info("*****staring TC001**********");
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		hp.clickLogin();
		
		LoginPage lp = new LoginPage(driver);
		lp.setemail(p.getProperty("email"));
		lp.setpwd(p.getProperty("password"));
		
		lp.clkcontinue();
		
	}


















}
