package Utility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Pageframework.BaseTest;

public class ActionclassUtility extends BaseTest {

WebDriver driver=BaseTest.getDriver();
Actions action = new Actions(driver);
	
public void performSedkeys(WebElement element, String text) {
	action.sendKeys(element, text).build().perform();
}

public void performMouseClick(WebElement element) {
	action.click(element).build().perform();
}

public void performRightClick(WebElement element) {
	action.contextClick().build().perform();
}
	
public void performdoubleClick(WebElement element) {
	action.doubleClick(element).build().perform();
}

public void moveToElementAndClick(WebElement element) {
	action.moveToElement(element).click().build().perform();
}

public void performDragAndDrop(WebElement source,WebElement destination) {
	action.clickAndHold(source).moveToElement(destination).release().build().perform();
}

}
