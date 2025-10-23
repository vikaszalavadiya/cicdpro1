package base;

import org.testng.annotations.AfterMethod;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LoginPage;
import utils.ConfigReader;


// Parent Class
public class BaseTest2 {
	
	//private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	public WebDriver driver;
	
	// This method for - pass drive to listener class
	public WebDriver getDriver() {
        return  driver;
    }
	
	public WebDriver initializeDriver() throws IOException {	
		
		String BrowserName = ConfigReader.get("browser");
		
      
    	//==================================================
        //Select the Browser
       //==================================================
		if(BrowserName.equalsIgnoreCase("chrome")) {
			
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();					
		}
		else if(BrowserName.equalsIgnoreCase("firefox")) {
			//FireFox		
		}
		
		
		else if(BrowserName.equalsIgnoreCase("edge")) {
			//Edge		
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		
		//==================================================
		//get url from Config Properties file and Load the URL
		driver.get(ConfigReader.get("url"));
		
		
		return driver;	
	}
	
	//==================================================
    //Take a Screenshot Method 
   //==================================================

	public String getScreenshort(String testCaseName, WebDriver driver) throws IOException {
		

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(src, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";

	}
	
	//==================================================
    //Lunch the Application 
   //==================================================
	@BeforeMethod
	public void LunchApplication() throws IOException {	
		driver = initializeDriver();	
	}
	
	//==================================================
    //Close the Application 
   //==================================================
	@AfterMethod
	public void tearDown() {
		driver.quit();
		
	}

}


















