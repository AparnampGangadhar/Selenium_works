package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class Home_Page {

	WebDriver driver;

@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")WebElement dropdown;
@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select/option[1]")WebElement atoz;
@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]")WebElement addtocart;
@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")WebElement carticon;
@FindBy(xpath="//*[@id=\"checkout\"]")WebElement checkout;

	
public Home_Page(WebDriver driver) {	

this.driver=driver;

PageFactory.initElements(driver, this);


}
// drop down button -click
@Test(priority=1)


public void Drop_Down() {
	dropdown.click();
	atoz.click();
	
}

//add to cart 

@Test(priority=2)
public void Addto_Cart() {
	addtocart.click();
	carticon.click();

	
}

//cart button click --

@Test(priority=3)
public void Cart_Icon() {
	
	carticon.click();
	
}
// checkout button --click

@Test(priority=4)
public void Checkout() {
	checkout.click();
	
	
}

@Test 
public String tittle() {
	
return driver.getTitle();	

}
}



		
