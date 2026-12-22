package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utilities.ElementUtils;

public class LoginPage {
	
	WebDriver webDriver;
	ElementUtils elementUtils;
	
	private final By userName=By.xpath("//input[@id='user-name']");
	private final By passWord=By.xpath("//input[@id='password']");
	private final By loginbutton=By.xpath("//input[@id='login-button']");
	private final By errormsg=By.xpath("//h3[@data-test='error']");
	
	
	public LoginPage(WebDriver driver) {
		this.webDriver=driver;
		this.elementUtils=new ElementUtils(driver);
		
	}
	
	public void enterUsername(String username) {
		elementUtils.senKeys(userName, username);
	}
	
	public void enterPassword(String password) {
		elementUtils.senKeys(passWord, password);
	}
	public void clickLogin() {
		elementUtils.click(loginbutton);
	}
	public String getErrorMessage() {
		return elementUtils.getText(errormsg);
	}
	public void login(String username, String password ) {
		enterUsername(username);
		enterPassword(password);
		clickLogin();
		
	}

}
