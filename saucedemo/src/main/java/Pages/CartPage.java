package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utilities.ElementUtils;

public class CartPage {
    
	private final WebDriver driver;
	private final ElementUtils elementUtils;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		elementUtils=new ElementUtils(driver);
	}
	
	private final By pageTitle=By.xpath("//span[@class='title']");
	private final By productNames=By.xpath("//div[@class='inventory_item_name']");
	private final By productPrices=By.xpath("//div[@class='inventory_item_price']");
	private final By continueShoppingButton=By.xpath("//button[@id='continue-shopping']");
	private final By checkOutButton=By.xpath("//button[@id='checkout']");
	
	public String getpageTitle() {
		return elementUtils.getText(pageTitle);
	}
	
	public List<String> getCartProductNames(){
		List<WebElement> getproducts=driver.findElements(productNames);
		List<String> ProductNames= new ArrayList<>();
		for(WebElement products: getproducts ) {
			ProductNames.add(products.getText());
		}
		
		return ProductNames;
		
	}
	
	public List<String> getCartProductPrices(){
		List<WebElement> getproducts=driver.findElements(productPrices);
		List<String> ProductPrices= new ArrayList<>();
		for(WebElement products: getproducts ) {
			ProductPrices.add(products.getText());
		}
		
		return ProductPrices;
		
	}
	
	public int getCartProductCount(){
		List<WebElement> getproducts=driver.findElements(productNames);
		return getproducts.size();
		
	}
	
	public void continueShopping(){
		elementUtils.click(continueShoppingButton);
		
	}
	
	public void clickCheckOut(){
		elementUtils.click(checkOutButton);
		
	}
	
	public void removeProduct(String productNme){
		elementUtils.click(remove(productNme));
		
	}
	
	private By remove(String PdNm) {
		
		return By.xpath("//div[@class='cart_item']//div[text()='"+PdNm+"']/following::button");
		
	}

}
