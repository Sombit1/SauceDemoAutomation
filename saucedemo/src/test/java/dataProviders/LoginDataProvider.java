package dataProviders;

import org.testng.annotations.DataProvider;

import Utilities.ExcelUtils;



public class LoginDataProvider  {
	//use it when DataProvider is hardcoded with java
//	@DataProvider(name="loginData")
//	public Object[][] getLoginData(){
//		
//		return new Object[][] {{ "standard_user","secret_sauce",true},
//			{ "locked_out_user","secret_sauce",false},
//			{ "problem_user","secret_sauce",false},
//			{ "error_user","secret_sauce",false}
//			
//		};
//		
//	}
	
	
	//use it when datas are coming from excel sheet
	@DataProvider(name="loginData")
	public Object[][] getLoginData() throws Exception{
	String filePath= "I:\\Automation\\saucedemo\\src\\test\\resources\\testData\\loginData.xlsx";
	return ExcelUtils.readExcel(filePath);
	
}

}
