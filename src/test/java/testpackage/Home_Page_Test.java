package testpackage;

import org.testng.annotations.Test;

import basepackage.BASECLASS;

public class Home_Page_Test extends BASECLASS {

	//@Test(priority=1) method to drop down handling

	@Test(priority=1)
	public void title() {
		
		String exp="Swag Lab";
		String actual=homeobj.tittle();
		
		if(exp.equals(actual)) {
			System.out.println("pass");
		}
		else {
			System.out.println("failed");
		}
		
	}
		
	@Test(priority=2)
	public void drop_down_test() {
		obj.login("standard_user","secret_sauce");
		homeobj.Drop_Down();
		
	}
	
	@Test(priority=3)
	public void Add_to_cart_Test() throws InterruptedException{
		homeobj.Addto_Cart();
		homeobj.Cart_Icon();

		
		}

	
	@Test(priority=4)
	public void Checkout_Test() {
		homeobj.Checkout();
		
	}
	
//extend base package 
//@Test(priority=1) method for title verification
//@Test (priority=3) method for add to cart 

}
	

