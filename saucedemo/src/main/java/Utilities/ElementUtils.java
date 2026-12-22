package Utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ElementUtils {
	
	WebDriver driver;
	waitUtils waitUtils;
	
	public ElementUtils(WebDriver driver) {
		this.driver=driver;
		this.waitUtils=new waitUtils(driver);
		
	}
	
	public void click(By Locator) {
		
		waitUtils.waitForClickable(Locator).click();
	}
	
	public void senKeys(By Locator, String Value) {
		waitUtils.waitForVisibility(Locator).clear();
		waitUtils.waitForVisibility(Locator).sendKeys(Value);
	}
	
	public String getText(By Locator) {
		return waitUtils.waitForVisibility(Locator).getText();
	}
	
	public boolean isDisplayed(By Locator) {
		return waitUtils.waitForVisibility(Locator).isDisplayed();
	}
	public void clear(By Locator) {
		waitUtils.waitForVisibility(Locator).clear();
	}
	

}
