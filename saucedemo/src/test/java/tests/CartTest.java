package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CartPage;
import Pages.InventoryPage;
import Pages.LoginPage;

public class CartTest extends BaseTest {

	private void loginAndAddProduct() {
		LoginPage loginpage=new LoginPage(driver);
		loginpage.login("standard_user","secret_sauce");
		InventoryPage inventorypage =new InventoryPage(driver);
		inventorypage.addProductToCart("Sauce Labs Onesie");
		inventorypage.openCart();
	}

	@Test(groups= {"smoke"})
	public void verifyCartPageDisplayed() {
		
		loginAndAddProduct();
		CartPage cartpage= new CartPage(driver);
		Assert.assertEquals(cartpage.getpageTitle(),"Your Cart","PageDisplayed Failed");
		
	}
	
	@Test
	public void verifyCartPageProducts() {
		
		loginAndAddProduct();
		CartPage cartpage= new CartPage(driver);
		List<String> ProductNames=cartpage.getCartProductNames();
		System.out.println(ProductNames);
		
	}
	
	@Test
	public void verifyRemoveProductsFromCart() {
		
		loginAndAddProduct();
		CartPage cartpage= new CartPage(driver);
		cartpage.removeProduct("Sauce Labs Onesie");
		Assert.assertEquals(cartpage.getCartProductCount(),0,"Your Product is not removed");
		
	}
	
	@Test
	public void verifycontinueShopping() {
		
		loginAndAddProduct();
		CartPage cartpage= new CartPage(driver);
		cartpage.continueShopping();
		Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/inventory.html"),"Continue Navigation failed");
		
	}
	

}
