package synechron.OrangeHRMApp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Pageframework.BaseTest;

public class HRMPage extends BaseTest{
	
	public HRMPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	 @FindBy(id = "txtUsername")
	 WebElement usernametxt;
	 
	 @FindBy(name = "txtPassword")
	 WebElement passwordtxt;

	 @FindBy(xpath = "//input[@value='LOGIN']")
	 WebElement loginBtn;
	 
	 public void enterUserID (String txt) {
		 usernametxt.sendKeys(txt);
	 }
	 
	 public void enterPassword (String txt) {
		 passwordtxt.sendKeys(txt);
	 }
	 
	 public void login () {
		 loginBtn.click();
		 driver.close();
	 }
	 
}
