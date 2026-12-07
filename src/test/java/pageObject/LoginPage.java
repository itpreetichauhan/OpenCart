package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	public LoginPage(WebDriver driver){
		super(driver);
	}
	
	@FindBy(xpath="//input[@placeholder='E-Mail Address']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	WebElement txtpwd;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement btnContinue;

	
	public void setemail(String email)
	{
		txtemail.sendKeys(email);;
	}
	
	public void setpwd(String pwd)
	{
		txtpwd.sendKeys(pwd);;
	}
	
	public void clkcontinue()
	{
		btnContinue.click();
	}
}
