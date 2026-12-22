package tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.LoginPage;
import dataProviders.LoginDataProvider;

public class LoginTest extends BaseTest{
	
	@Test(groups= {"smoke","regression"})
	public void verifyValidLogin() {
		
		LoginPage loginPage=new LoginPage(driver);
		loginPage.login("standard_user","secret_sauce");
		Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html","Login Failed");
		
	}
//	@Test(dataProvider="loginData",dataProviderClass=LoginDataProvider.class)
//	public void verifyMultipleLoginUser(String username,String password,String expectedResult) {
//		LoginPage loginPage=new LoginPage(driver);
//		loginPage.login(username,password);
//		
//		if(expectedResult.equalsIgnoreCase("true")) {
//			Assert.assertTrue(driver.getCurrentUrl().contains("https://www.saucedemo.com/inventory.html"));
//		}
//		else {
//			Assert.assertTrue(loginPage.getErrorMessage().length()>0,"Expected an error msg");
//		}
//	}
	
	@Test(groups= {"regression"})
	public void verifyInValidUserName() {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.login("locked_out_user","secret_sauce");
		Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Sorry, this user has been locked out."), "verification failed1");
	}
	@Test
	public void verifyInValidPassword() {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.login("standard_user","wrongpssword");
		Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Username and password do not match any user in this service"), "verification failed2");
	}
	@Test
	public void verifyEmptyUserName() {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.login("","secret_sauce");
		Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Username is required"), "verification failed3");
	}
	@Test
	public void verifyEnptyPassword() {
		LoginPage loginPage=new LoginPage(driver);
		loginPage.login("standard_user","");
		Assert.assertTrue(loginPage.getErrorMessage().contains("Epic sadface: Password is required"), "verification failed4");
	}

}
