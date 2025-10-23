package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractComponent;


//==================================================
//extend the parent Class (AbstractComponent)
public class LoginPage extends AbstractComponent {
	
	WebDriver driver;

	// Initialization
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);	
	}
	
	//==================================================
	// Locators
	//==================================================
	@FindBy(name ="username") 
	WebElement username;
	
	@FindBy(name = "password") 
	WebElement password;
	
	@FindBy(css = "button[type='submit']") 
	WebElement submit;
	
	@FindBy(css = "[class*='flyInOut']") 
	WebElement errorMessage;
	
	@FindBy(xpath = "//button[normalize-space()='Upgrade']")
	WebElement click;
	
	
	//==================================================
	//Action Method
	//==================================================

	//Action Method for login page inputs
	public void loginApplication(String email, String psk) throws InterruptedException {
		username.clear();
		password.clear();
		username.sendKeys(email);
		password.sendKeys(psk);
		Thread.sleep(1000);
		submit.click();
		
		
		//// Create the object for other page here
		//ProductCatalogue productcatalogue = new ProductCatalogue(driver);
		//return  productcatalogue;
	}
	
	public void sideMenu() throws InterruptedException {
		click.click();
	}
	
	
	//Action Method
		public String getErrorMessage() {
			waitForWebElementToAppear(errorMessage);
			return errorMessage.getText();
			
		}
	
	
	
	

}
