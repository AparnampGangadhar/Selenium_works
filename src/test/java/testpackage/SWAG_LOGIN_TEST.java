package testpackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basepackage.BASECLASS;
import pagepackage.SWAG_LOGIN;

public class SWAG_LOGIN_TEST  extends BASECLASS{
	
	
	
	
	WebDriver driver;
	
	
	/*
	 * @BeforeTest
	 * 
	 * public void Setup() {
	 * 
	 * driver= new ChromeDriver(); driver.get("https://www.saucedemo.com/");
	 * driver.manage().window().maximize();
	 * 
	 * }
	 */
	
	
	@Test (priority=1)

	public void loginvalidation() {
		
		obj.login("standard_user","secret_sauce");
		
}
	
	@Test(priority=2)
	
public void logincheck() {
		
	String Exptedurl="https://www.saucedemo.com/";// home page url
		
	String Actualurl=obj.URL_Validation();
	
		
	if(Exptedurl.equals(Actualurl)) {
		System.out.println("Login pass");
		

	}
	else {
		System.out.println("Login failed");
	}
		
	}	
}
