package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utilities.ElementUtils;

public class InventoryPage {
	
	private final WebDriver driver;
	private final ElementUtils elementUtils;
	
	public InventoryPage(WebDriver driver) {
		this.driver=driver;
		elementUtils=new ElementUtils(driver);
	}
	
	private final By pageTitle=By.xpath("//span[@class='title']");
	private final By cart=By.xpath("//a[@data-test='shopping-cart-link']");
	private final By productList=By.xpath("//div[@class='inventory_list']");
	private final By productName=By.xpath("//div[@class='inventory_item_name ']");
	private final By productPrice=By.xpath("//div[@class='inventory_item_price']");
	
	
	public String getpageTitle() {
		return elementUtils.getText(pageTitle);
	}
	
	public List<String> getProductNames(){
		
		List<WebElement> products= driver.findElements(productName);
		List<String> productNames= new ArrayList<>();
		for(WebElement prdts : products) {
			productNames.add(prdts.getText());
		}
		return productNames;
	}
	
    public List<String> getProductPrice(){
		
		List<WebElement> products= driver.findElements(productPrice);
		List<String> productPrices= new ArrayList<>();
		for(WebElement prdts : products) {
			productPrices.add(prdts.getText());
		}
		return productPrices;
	}
    
    public int getProductCount() {
    	List<WebElement> products= driver.findElements(productName);
    	return products.size();
    	
    }
    
    public void openCart() {
    	elementUtils.click(cart);
    }
    
     public By getAddToCartButton(String productName) {
    	 return By.xpath("//div[text()='"+productName+"']/ancestor::div[@class='inventory_item_description']//button");
     }
    
    public void addProductToCart(String productname) {
    	elementUtils.click(getAddToCartButton(productname));
    }

}
