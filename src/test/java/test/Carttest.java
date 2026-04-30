package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.Baseclass;
import page.Cartpage;

public class Carttest extends Baseclass {
	
	@Test(priority=7)
	public void cartlink() {
		
		cb.cartclick();
	}
		@Test(priority=8)
		public void removetext() {
			
			String txt=cb.verifyremove();
			Assert.assertTrue(txt.contains("Remove"));
			
			
		}
		@Test(priority=9)
		public void continueshopping() {
			
			boolean b=cb.continueshp();
			System.out.println(b);
			
		}
		@Test(priority=10)
		public void check() {
			
			cb.checkout();
			
		}
		
	}
	


