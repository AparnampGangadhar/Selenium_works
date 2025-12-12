package basepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepackage.Cart_Page;
import pagepackage.Home_Page;
import pagepackage.SWAG_LOGIN;

public class BASECLASS {

	public static WebDriver driver;
	
	public SWAG_LOGIN obj;
	public Home_Page homeobj;
	public Cart_Page cartobj;
	

	
@BeforeClass
	
	public void Setup() {
	
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--incognito");
	
	    driver=new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
}

@BeforeMethod

public void objmethod() {

	 obj=new SWAG_LOGIN(driver);
	 
	 homeobj= new Home_Page(driver);
	 
	 cartobj= new Cart_Page(driver);
	 

    }
}