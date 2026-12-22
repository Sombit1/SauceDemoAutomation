package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Utilities.ElementUtils;

public class checkOutOverviewPage {
	
	WebDriver driver;
	ElementUtils elementUtils;
	
	public checkOutOverviewPage(WebDriver driver){
		this.driver=driver;
		this.elementUtils=new ElementUtils(driver);
	}
	
	private final By productNames=By.xpath("//div[@class='cart_item_label']");
	private final By productPrices=By.xpath("//div[@class='inventory_item_price']");
	private final By paymentInformation=By.xpath("//div[@data-test='payment-info-value']");
	private final By shippingInformation=By.xpath("//div[@data-test='shipping-info-value']");
	private final By tax=By.xpath("//div[@data-test='tax-label']");
	private final By pageTitle=By.xpath("//span[@class='title']");
	private final By total=By.xpath("//div[@data-test='total-label']");
	private final By finishButton=By.xpath("//button[@id='finish']");
	private final By cancelButton=By.xpath("//button[@id='finish']");
	
	
	 public String getpageTitle() {
			return elementUtils.getText(pageTitle);
		}
	 public List<String> getProductNames(){
		 List<WebElement> productnames=driver.findElements(productNames);
		 List<String> ProductNames= new ArrayList<>();
		 for( WebElement pd: productnames  ) {
			 ProductNames.add(pd.getText());
		 }
		 return ProductNames;
		 
	 }
	 public List<String> getProductPrices(){
		 List<WebElement> productprices=driver.findElements(productPrices);
		 List<String> ProductPrices= new ArrayList<>();
		 for( WebElement pd: productprices ) {
			 ProductPrices.add(pd.getText());
		 }
		 return ProductPrices;
		 
	 }
	 public String  getTax() {
		 return elementUtils.getText(tax);
		 
	 }
	 public String  getTotal() {
		 return elementUtils.getText(total);
		 
	 }
	 public void  clickFinish() {
		
		 elementUtils.click(finishButton);
		 
	 }
	 public void  clickCancel() {
			
		 elementUtils.click(cancelButton);
		 
	 }
	
	

}
