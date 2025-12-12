package pagepackage;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_Page {
	
	 WebDriver driver;

	
	@FindBy(xpath="//*[@id=\"first-name\"]")WebElement First_Name;
	@FindBy(xpath="//*[@id=\"last-name\"]")WebElement Last_Name;
	@FindBy(xpath="//*[@id=\"postal-code\"]")WebElement Postal_Code;
	@FindBy(xpath="//*[@id=\"continue\"]")WebElement Continue;
	@FindBy(xpath="//*[@id=\"finish\"]")WebElement Finish;
	
	
	
	
	public Cart_Page(WebDriver driver) {
		this.driver =driver;
		PageFactory.initElements(driver,this);
		
	}

	public void form(String FirstName, String LastName, String PostalCode) {
		
		First_Name.sendKeys(FirstName);
		Last_Name.sendKeys(LastName);
		Postal_Code.sendKeys(PostalCode);
		Continue.click();
		Finish.click();
	}

	public void Screenshot() throws IOException {
		
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("C:\\Users\\aparn\\OneDrive\\Desktop\\Salenium works\\ScreenShot\\thankyou.png"));
		System.out.println("Successfully saved");	}
		
	}

