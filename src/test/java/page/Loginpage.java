package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Loginpage {
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"user-name\"]")
	WebElement user;
	@FindBy(xpath="//*[@id=\"password\"]")
	WebElement pass;
	@FindBy(xpath="//*[@id=\"login-button\"]")
	WebElement button;
	
	public Loginpage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
public void setValues(String username,String passwd) {
		
        user.clear();
		user.sendKeys(username);
		pass.clear();
		pass.sendKeys(passwd);
	}
	public void loginclick() {
		
		button.click();
		
	}

	

}
