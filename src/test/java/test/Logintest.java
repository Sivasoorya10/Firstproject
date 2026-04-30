package test;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.Baseclass;
import utilities.Configreader;



public class Logintest extends Baseclass {
	
	@Test
	public void logintest() throws Exception {
		String un=Configreader.getProperty("username");
		String pass=Configreader.getProperty("password");
		sd.setValues(un,pass);
		sd.loginclick();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.urlContains("inventory"));
		String act=driver.getTitle();
		String exp="Swag Labs";
		Assert.assertEquals(act,exp);
		Thread.sleep(2000);
	
		
	}

}
