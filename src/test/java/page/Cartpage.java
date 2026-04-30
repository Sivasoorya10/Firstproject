package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")
	WebElement cart;
	@FindBy(xpath="//*[@id=\"remove-sauce-labs-fleece-jacket\"]")
	WebElement remove;
	@FindBy(xpath="//*[@id=\"continue-shopping\"]")
	WebElement cont;
	@FindBy(xpath="//*[@id=\"checkout\"]")
	WebElement check;
	
	public Cartpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	
	public void cartclick() {
		System.out.println("inside cart click");
		cart.click();
	}
	public String verifyremove() {
		String rem=remove.getText();
		System.out.println("remove button text="+rem);
		return rem;
		
	}
	public boolean continueshp() {
		boolean b=cont.isDisplayed();
		return b;
		
	}
	public void checkout() {
		check.click();
		
	}

}
