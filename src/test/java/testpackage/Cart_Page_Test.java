package testpackage;

import java.io.IOException;

import org.testng.annotations.Test;

import basepackage.BASECLASS;

public class Cart_Page_Test extends BASECLASS {
	
	@Test(priority=1)
	
public void setvalues() {
		
		obj.login("standard_user","secret_sauce");
		homeobj.Addto_Cart();
		homeobj.Checkout();
		cartobj.form("Aparna","mp","98876");
		
	}
	
	@Test(priority=2)
	public void screenshot() throws IOException {
		cartobj.Screenshot();
	}
	
	
}


