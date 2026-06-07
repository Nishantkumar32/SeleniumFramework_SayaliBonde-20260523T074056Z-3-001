package Pageframework;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.testng.ITestResult;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


import ConfigUtil.ConfigRead;
import Reports.LogListner;

public class BaseTest {

	public static WebDriver driver;
	static HashMap<String,String> config= ConfigRead.builddefaultConfiguration();
	
	@BeforeClass(alwaysRun=true)
	public void createBrowser() {
		driver= initiateDriver();
		setBrowserWindow(driver);
		driver.get(config.get("env.baseurl"));
	}
	
	
	/**
	 *@name getDriver
	 *
	 *@description Get the current Webdriver instance
	 *@return WebDriver || Webdriver instance
	 *@param
	 *@author SayaliBonde
	 */
	public static WebDriver getDriver()
	{
		return driver;
	}
	
	/**
	 *@name checkwebdriver
	 *
	 *@description Check the browser ,if browser is null then  Re-initiate  the browser
	 *@return
	 *@param
	 *@author SayaliBonde
	 */
	@BeforeMethod(alwaysRun=true)
	public void checkwebdriver() {
		try {
			driver.getWindowHandles();
			driver.getTitle();
			
			
		}catch(WebDriverException e) {
			System.out.println("Restarting browser");
			driver= initiateDriver();
			setBrowserWindow(driver);
			driver.get(config.get("env.baseurl"));
		}
	}

	/**
	 *@name initiateDriver
	 *
	 *@description initiate the web driver
	 *@return WebDriver || Webdriver instance
	 *@param
	 *@author SayaliBonde
	 */
	public static WebDriver initiateDriver() {
		String browser=config.get("env.browser");
		switch(browser) {
		case "FireFox":
			System.setProperty("webdriver.gecko.driver", ".//drivers//geckodriver.exe");
			driver= new FirefoxDriver();
			break;
		case "IE":
			System.setProperty("webdriver.ie.driver", ".//drivers//IEDriverServer.exe");
			driver= new InternetExplorerDriver();
			break;
		case "Chrome":
			System.setProperty("webdriver.chrome.driver", ".//drivers//chromedriver.exe");
			driver= new ChromeDriver();
			break;
			default:
				System.out.println("Invalid Browser");
		}
		
		return driver;
	}
	
	/**
	 *@name setBrowserWindow
	 *
	 *@description Maximize the open browser window
	 *@return void
	 *@param driver|| Webdriver instance
	 *@author SayaliBonde
	 */
	public static void setBrowserWindow(WebDriver driver) {
		if(driver !=null) {
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
		}
		
	}
	
	/**
	 *@name takeScreenShot
	 *
	 *@description Take the Screen shoot of Current Desktop screen
	 *@return void
	 *@param createfolder|| Log folder name
	 *@param methodName||Test method name
	 *@author SayaliBonde
	 */
	public static void takeScreenShot(String methodName,String createfolder) {
	   	 File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	   	 System.out.println();
	     //The below method will save the screen shot in d drive with test method name 
	        try {
	        	String screenshootname=methodName+"_"+LogListner.generateFoldername()+".png";
	        	System.out.println(".//Log//"+createfolder+"//"+screenshootname);
	        	System.out.println();
				FileUtils.copyFile(scrFile, new File(".//Log//"+createfolder+"//"+screenshootname));
				//System.out.println("***Placed screen shot in "+screenshootname+" ***");
			} catch (IOException e) {
				e.printStackTrace();
			}
	        
	        driver.close();
	}
}
