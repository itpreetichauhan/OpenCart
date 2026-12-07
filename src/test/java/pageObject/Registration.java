package pageObject; 

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Registration extends BasePage {
	
	public Registration(WebDriver driver)
	{
		super(driver);
	}
  //Registration field
	@FindBy(xpath="//input[@placeholder=\"First Name\"]")
	WebElement txtFirstName;

	@FindBy(xpath="//input[@placeholder=\"Last Name\"]")
	WebElement txtLastName;
	
	@FindBy(xpath="//input[@placeholder=\"E-Mail\"]")
	WebElement txtEmail;
	
	@FindBy(xpath="//input[@placeholder=\"Telephone\"]")
	WebElement txtPhone;
	
	@FindBy(xpath="//input[@placeholder=\"Password\"]")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@placeholder=\"Password Confirm\"]")
	WebElement txtComfirmPassword;

	@FindBy(xpath="//input[@type=\"checkbox\"]")
	WebElement chkPrivacyPolicy;

	@FindBy(xpath="//input[@type=\"submit\"]")
	WebElement btnsubmit;
	
	//All error message
    @FindBy(css = "div.text-danger")
    private List<WebElement> errorMessages;
    
    // Common reusable method
	public void setFirstName(String firstname)
	{
		txtFirstName.sendKeys(firstname);
	}
	
	public void setLastName(String lastname)
	{
		txtLastName.sendKeys(lastname);
	}
	
	public void setEmail(String email)
	{
		txtEmail.sendKeys(email);
	}
	
	public void setTelephone(String telephone)
	{
		txtPhone.sendKeys(telephone);
	}
	
	public void setPassword(String password)
	{
		txtPassword.sendKeys(password);
	}
	
	public void setConfirmPassword(String password)
	{
		txtComfirmPassword.sendKeys(password);
	}
	
	// Privacy policy check handling
    
	public void acceptPrivacyPolicy() {
        if (!chkPrivacyPolicy.isSelected()) {
            chkPrivacyPolicy.click();
        }
    }
	
	//Submit registration
	public void setContinue()
	{
		btnsubmit.click();
	}
	
	// Reusable error message method
	
	public String getErrorMsg(int index)
	{
		try {
			return errorMessages.get(index).getText();
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
}  
	