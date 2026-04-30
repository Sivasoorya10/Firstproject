package test;

import org.testng.annotations.Test;

import base.Baseclass;
import page.Checkoutpage;

public class Checkouttest extends Baseclass{
	
	@Test(priority=11)
	public void fields() {
		
		co.fields("Sivasoorya","v","686673");
	}
	@Test(priority=12)
	public void click() {
		co.continuebutton();
		
	}
	@Test(priority=13)
	public void finish() {
		co.finishshop();
	}

}
