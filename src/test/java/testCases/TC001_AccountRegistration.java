package testCases; 

import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.Registration;

public class TC001_AccountRegistration extends BaseClass {

	@Test
	public void Account_Registration() throws InterruptedException
	{
		logger.info("*****staring TC001**********");
		HomePage hp = new HomePage(driver);
		hp.clickMyaccount();
		logger.info("clicked on MyaccountLink");
		hp.clickRegister();
		logger.info("clicked on Registrationlink");
		
		logger.info("providing user registraion detail");
		Registration reg = new Registration(driver);
		reg.setFirstName(randomString());
		reg.setLastName(randomString());
		reg.setEmail(randomString()+"@gmail.com");
		reg.setTelephone("randomNumeric");
		reg.setPassword("Test@123");
		reg.setConfirmPassword("Test@123");
		reg.acceptPrivacyPolicy();
		Thread.sleep(20);
		reg.setContinue();
	
		
		/*
		String[] expectedMessages = {
			    "First Name must be between 1 and 32 characters!",
			    "Last Name must be between 1 and 32 characters!",
			    "E-Mail Address does not appear to be valid!",
			    "Telephone must be between 3 and 32 characters!",
			    "Password must be between 4 and 20 characters!",
			    "Password confirmation does not match password!"
			};

			for (int i = 0; i < expectedMessages.length; i++) {

			    String actualMessage = reg.getErrorMsg(i);

			    Assert.assertEquals(actualMessage, expectedMessages[i],
			            "Validation failed at index: " + i);
			}
			*/
		hp.clickLogin();
		
	}
	

}