package test;



import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.Baseclass;


public class Homepagetest extends Baseclass{
	
	@Test(priority=1)
	public void verify() {
		
	String src=hp.Productsverification();
	Assert.assertTrue( src.contains("Products"));
	}
	@Test(priority=2)
	public void link() {
		int li = hp.linkcount();
		System.out.println("total no of links:"+li);
	}
	@Test(priority=3)
	public void dropdown() {
		hp.dropdown();
	}
	@Test(priority=4)
	public void cartebl() {
		Boolean c=hp.cart();
		System.out.println(c);
		
	}
	@Test(priority=5)
	public void carttext() {
		String buttn=hp.buttontext();
		String exp="Add to cart";
		Assert.assertEquals(buttn,exp,"text is not matchedd");
		
	}
	@Test(priority=6)
	public void cartclick() {
		hp.buttonclick();
		System.out.println("addto cart button click");
		
	}
	
	

}
