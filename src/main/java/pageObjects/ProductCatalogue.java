package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractComponent;

//==================================================
// extend the parent Class (AbstractComponent)
public class ProductCatalogue extends AbstractComponent{
	
	WebDriver driver;
	public ProductCatalogue (WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// product store the list of array
	// store the element
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	// store only Locator for pass Parent class method
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMessage = By.cssSelector("#toast-container");
	
	// Method for wait , this is call to the  parent class
	public List<WebElement> getProductList() {
		//pass the locator to parent class 
		waitForElementToAppear (productsBy);
		return products;
	}
	
	// Method for get the product from list
	public WebElement getProductByName (String productName) {
		
		WebElement prod =  getProductList().stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	// Method for add product to cart
	public void addProductToCart(String productName) throws InterruptedException{
		WebElement prod = getProductByName(productName);	
		prod.findElement(addToCart).click();
		waitForElementToAppear (toastMessage);
		//waitForElementToDisappear(spinner);
	}
	
	
	

}
