package page;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"first-name\"]")
	WebElement first;
	@FindBy(xpath="//*[@id=\"last-name\"]")
	WebElement last;
	@FindBy(xpath="//*[@id=\"postal-code\"]")
	WebElement code;
	@FindBy(xpath="//*[@id=\"continue\"]")
	WebElement contin;
	@FindBy(xpath="//*[@id=\"finish\"]")
	WebElement finish;
	
	public Checkoutpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void fields(String firstname,String lastname,String pincode) {
		first.sendKeys(firstname);
		last.sendKeys(lastname);
		code.sendKeys(pincode);
	}
	public void continuebutton() {
		contin.click();
	}
		
		public void finishshop() {
			finish.click();
			
			
		}
		
	}
	



