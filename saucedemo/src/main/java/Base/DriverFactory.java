package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
	
	//ThreadLocal WebDriver Instance
	private static final ThreadLocal<WebDriver> driver= new ThreadLocal<>();
	
	
	public static void initDriver(String browserName) {
		
		WebDriver webDriver;
		
		if(browserName== null || browserName.trim().isEmpty()) {
			throw new IllegalArgumentException( "Browser Name can not be null or Empty");
		}
		
		try {
			switch(browserName.trim().toLowerCase()) {
			
			case "edge":
				System.setProperty("webdriver.edge.driver","C:\\Users\\user\\Downloads\\EdgeDriver\\msedgedriver.exe");
				webDriver=new EdgeDriver();
				break;
				
			case "chrome":
				System.setProperty("webdriver.chrome.driver","C:\\Users\\user\\Downloads\\chromedriver-win64\\chromedriver.exe");
				webDriver=new ChromeDriver();
				break;
				
			default:
				
				throw new IllegalArgumentException("Unsupported Browser: "+ browserName);
				
				
			}
			driver.set(webDriver);
		}
			catch(Exception e) {
				throw new IllegalArgumentException("Failed to initialze browser: "+ browserName);
			}
		}
	
	//Get Current Thread's WebDriver
	public static WebDriver getDriver() {
		
		WebDriver webDriver= driver.get();
			if(webDriver==null) {
				throw new IllegalArgumentException("WebDriver is not initialze. Call the initDriver() first");
			}
		return webDriver;
		
		}
	
     public static WebDriver getDriverIfAvailable() {
		
		return  driver.get();
		
		}
	
	public static void quitDriver() {
		
		WebDriver webDriver= driver.get();
		
		try {
			if(webDriver!=null)
				webDriver.quit();
		}finally {
			driver.remove();
		}
		
	}
	
	
	}
	


