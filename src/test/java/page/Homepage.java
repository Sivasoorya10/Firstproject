package page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Homepage {
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement drop;
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]")
	WebElement cartenable;
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-fleece-jacket\"]")
	WebElement cartbutton;
	
	@FindBy(tagName = "a")
	List<WebElement> li;
	
	
	
	public Homepage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public String Productsverification() {
		return driver.getPageSource();		
	}
	public int linkcount() {
	   
	    return  li.size();
	    
	}
	public void dropdown() {
		Select sel=new Select(drop);
		sel.selectByValue("hilo");
	}
	public Boolean cart() {
		Boolean b=cartenable.isEnabled();
		return b;
		}
	public String buttontext() {
		String carttext=cartenable.getText();
		System.out.println("carttext="+carttext);
		return carttext;
		
	}
	public void buttonclick() {
		cartbutton.click();
		
	}
}
