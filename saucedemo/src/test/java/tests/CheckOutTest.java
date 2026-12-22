package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.CartPage;
import Pages.CheckOutCompletePage;
import Pages.CheckOutPage;
import Pages.InventoryPage;
import Pages.LoginPage;
import Pages.checkOutOverviewPage;

public class CheckOutTest extends BaseTest {
	
	private void openCheckOutPge() {
		LoginPage loginpage=new LoginPage(driver);
		loginpage.login("standard_user","secret_sauce");
		InventoryPage inventorypage =new InventoryPage(driver);
		inventorypage.addProductToCart("Sauce Labs Onesie");
		inventorypage.openCart();
		CartPage cartpage= new CartPage(driver);
		cartpage.clickCheckOut();
		
	}
	
	@Test(groups={"smoke"})
	public void verifyCheckoutOverview() {
		openCheckOutPge();
		CheckOutPage checkoutpage =new CheckOutPage(driver);
		checkoutpage.fillOutInformation("Jhon","Doe","2345");
		checkoutpage.clickContinueButton();
		checkOutOverviewPage CheckOutOverviewPage= new checkOutOverviewPage(driver);
		Assert.assertEquals(CheckOutOverviewPage.getpageTitle(),"Checkout: Overview");
		Assert.assertTrue(CheckOutOverviewPage.getProductNames().contains("Sauce Labs Onesie"),"Product is missing from checkout overview");
		
	}
	
	@Test
	public void verifyOrderCompletion() {
		openCheckOutPge();
		CheckOutPage checkoutpage =new CheckOutPage(driver);
		checkoutpage.fillOutInformation("Jhon","Doe","2345");
		checkoutpage.clickContinueButton();
		checkOutOverviewPage CheckOutOverviewPage= new checkOutOverviewPage(driver);
		CheckOutOverviewPage.clickFinish();
		CheckOutCompletePage checkOutCompletePage= new CheckOutCompletePage(driver);
		Assert.assertEquals(checkOutCompletePage.getConfirmtionmsg(),"Thank you for your order!","Order Completion Failed");
		
	}

}
