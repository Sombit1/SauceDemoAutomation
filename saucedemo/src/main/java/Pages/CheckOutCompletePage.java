package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.ElementUtils;

public class CheckOutCompletePage {
	
	
	WebDriver driver;
	ElementUtils elementUtils;
	public CheckOutCompletePage(WebDriver driver) {
		this.driver=driver;
		this.elementUtils=new ElementUtils(driver);
	}
	
	private final By Confirmtionmsg=By.xpath("//h2[@class='complete-header']");
	private final By backButton=By.xpath("//button[@id='back-to-products']");
	
	public String getConfirmtionmsg() {
		return elementUtils.getText(Confirmtionmsg);
	}
	
	public void clickbackButton() {
		elementUtils.click(backButton);
	}

}
