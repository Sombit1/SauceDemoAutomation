package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CartPage;
import Pages.InventoryPage;
import Pages.LoginPage;

public class InventoryTest extends BaseTest {
	
	@Test(groups= {"smoke","regression"})
	public void verifyInventoryPageDisplayed() {
		System.out.println("Inventory driver: "+driver);
		LoginPage loginpage=new LoginPage(driver);
		loginpage.login("standard_user","secret_sauce");
		InventoryPage inventorypage =new InventoryPage(driver);
		Assert.assertEquals(inventorypage.getpageTitle(),"Products","Page title Validation got Failed");
	}
	
	
	@Test
	public void verifyInventoryPageProductCounts() {
		LoginPage loginpage=new LoginPage(driver);
		loginpage.login("standard_user","secret_sauce");
		InventoryPage inventorypage =new InventoryPage(driver);
		Assert.assertEquals(inventorypage.getProductCount(),6);
	}
	
	@Test
	public void verifyaddProductToCart() {
		LoginPage loginpage=new LoginPage(driver);
		loginpage.login("standard_user","secret_sauce");
		InventoryPage inventorypage =new InventoryPage(driver);
		inventorypage.addProductToCart("Sauce Labs Onesie");
		inventorypage.openCart();
		CartPage cartpage=new CartPage(driver);
		Assert.assertTrue(cartpage.getCartProductNames().contains("Sauce Labs Onesie"),"Product was not added to cart");
	}
	

}
