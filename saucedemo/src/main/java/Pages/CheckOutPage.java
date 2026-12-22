package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import Utilities.ElementUtils;

public class CheckOutPage {
	
	WebDriver driver;
	ElementUtils elementUtils;
	
	public CheckOutPage(WebDriver driver) {
		this.driver=driver;
		this.elementUtils=new ElementUtils(driver);
	}
	
	private final By firstName=By.xpath("//input[@id='first-name']");
	private final By lastName=By.xpath("//input[@id='last-name']");
	private final By postalCode=By.xpath("//input[@id='postal-code']");
	private final By Continue=By.xpath("//input[@id='continue']");
	private final By Cancel=By.xpath("//button[@id='cancel']");
	private final By pageTitle=By.xpath("//span[@class='title']");
	
	
	public void enterFirstName(String FirstName ) {
		elementUtils.senKeys(firstName,FirstName);	
	}
	
    public void enterLastName(String LastName ) {
		elementUtils.senKeys(lastName,LastName);	
	}
    
    public String getpageTitle() {
		return elementUtils.getText(pageTitle);
	}
    public void enterPostalCode(String PostalCode ) {
		elementUtils.senKeys(postalCode,PostalCode);	
	}
    
    public void clickContinueButton() {
		elementUtils.click(Continue);	
	}
    
    public void clickCancelButton() {
		elementUtils.click(Cancel);	
	}
	
    public void fillOutInformation(String FirstName,String LastName,String PostalCode) {
    	enterFirstName(FirstName);
    	enterLastName(LastName);
    	enterPostalCode(PostalCode);
	}
	

}
