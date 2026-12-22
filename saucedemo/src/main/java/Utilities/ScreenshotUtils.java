package Utilities;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import constant.FrameworkConstant;

public class ScreenshotUtils {
	
	public static String captureScreenShot(WebDriver driver, String testName) throws Exception {
		
		try {
			//create screenshot directory
			
			File directory= new File(FrameworkConstant.SCREENSHOT_PATH);
			
			if(!directory.exists()) {
				directory.mkdir();
			}
			
			//capture ScreenShot
			File source= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			
			//create screenshot file name
			
			String screenshotPath=directory.getAbsolutePath()+File.separator+testName + "-" + DateUtils.getCurrentDateTime()+ ".png";
			
			//save screenshot
			
			File destination= new File(screenshotPath);
			
			Files.copy(source.toPath(), destination.toPath());
			return destination.getAbsolutePath();
			
		}catch(IOException e) {
			throw new Exception("unable to capture the ScreenShot");
		}
	}

}
