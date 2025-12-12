package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class SWAG_LOGIN {
	
	WebDriver driver;
	
	
@FindBy(xpath="//*[@id=\"user-name\"]") WebElement username;
@FindBy(xpath="//*[@id=\"password\"]") WebElement password;
@FindBy(xpath="//*[@id=\"login-button\"]")WebElement loginbutton;


public  SWAG_LOGIN(WebDriver driver) {// constructors ilek call 
	
this.driver=driver;
PageFactory.initElements(driver,this);


}


public void login(String um, String pass) {
	
	username.sendKeys(um);
	password.sendKeys(pass);
	loginbutton.click();
}


	
public String URL_Validation() {
	return(driver.getCurrentUrl());
	
}

	
	
}
	
