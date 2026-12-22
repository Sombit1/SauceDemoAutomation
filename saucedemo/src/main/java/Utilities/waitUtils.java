package Utilities;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Config.ConfigReader;

public class waitUtils {
	
	WebDriver driver;
	
	public waitUtils(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public WebElement waitForVisibility(By Locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("explicitWait"))));
		return wait.until(ExpectedConditions.visibilityOfElementLocated( Locator));
	}
	
	public WebElement waitForClickable(By Locator) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("explicitWait"))));
		return wait.until(ExpectedConditions.elementToBeClickable(Locator));
		
	}
	
    public WebElement waitForPresence(By Locator) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Integer.parseInt(ConfigReader.getProperty("explicitWait"))));
		return wait.until(ExpectedConditions.presenceOfElementLocated(Locator));
		
	}

}
