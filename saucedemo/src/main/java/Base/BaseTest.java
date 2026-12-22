package Base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;


import Config.ConfigReader;

public class BaseTest {
	
	protected WebDriver driver;
	
	@Parameters("browser")
	@BeforeMethod(alwaysRun=true)
	public void setUp(@Optional ("firefox") String browserName) {
		
		String browser=browserName;
		String url= ConfigReader.getProperty("url");
		DriverFactory.initDriver(browser);
		driver=DriverFactory.getDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get(url);
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		DriverFactory.quitDriver();
		driver=null;
	}
	

}
