package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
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
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageObjects.LoginPage;
import utils.ConfigReader;


// Parent Class
public class BaseTest {
	
	//private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	public WebDriver driver;
	
	// This method for - pass drive to listener class
	public WebDriver getDriver() {
        return  driver;
    }
	
	public WebDriver initializeDriver() throws IOException {
		
		Properties prop = new Properties();
		String BrowserName;
		
		 if(System.getProperty("browser") != null) {
			 // Get browser name from command
			 BrowserName = System.getProperty("browser");	
		 }
		 else{
			 // call to ConfigReader class , to get data
		        BrowserName = ConfigReader.get("browser");
		 }
		 //String BrowserName = ConfigReader.get("browser");
		
      
    	//==================================================
        //Select the Browser
       //==================================================
		if(BrowserName.contains("chrome")) {
			
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();

			// Always use a unique user-data-dir (important for Jenkins/Linux)
		    options.addArguments("--remote-allow-origins=*");
		    options.addArguments("--no-sandbox");
		    options.addArguments("--disable-dev-shm-usage");
		    options.addArguments("--disable-gpu");
		    options.addArguments("--disable-notifications");
		    
			// Prevent "user data directory already in use" error
		    options.addArguments("--user-data-dir=/tmp/chrome-" + System.currentTimeMillis());
			
			// Run code in headless mode // otherwise Run code with Browser
			if (BrowserName.contains("headless")) {
				options.addArguments("--headless");
				
			}
			driver = new ChromeDriver(options);
			driver.manage().window().maximize();
		}
		else if(BrowserName.equalsIgnoreCase("firefox")) {
			//FireFox		
		}
		
		
		else if(BrowserName.equalsIgnoreCase("edge")) {
			//Edge		
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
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


















