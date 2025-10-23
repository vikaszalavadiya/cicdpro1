package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage1 {
	
	WebDriver driver;

	// Constructor
	public LoginPage1(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	//Locators
	@FindBy(css = "input[placeholder='Username']") 
	WebElement username;
	
	@FindBy(css = "input[placeholder='Password']") 
	WebElement password;
	
	@FindBy(css="button[type='submit']") 
	WebElement loginbtn;
	
	//Action Method for got to login page
	public void goToPage() {
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");	
	}

	//Action Method for login page inputs
	public void loginApplication(String email, String psk) {
		username.clear();
		password.clear();
		username.sendKeys(email);
		password.sendKeys(psk);
		loginbtn.click();
	}
	
	
	
	
	

}
