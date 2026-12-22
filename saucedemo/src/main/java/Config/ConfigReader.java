package Config;

import java.io.FileInputStream;
import java.util.Properties;

public final class ConfigReader {
	
	public static Properties prop=new Properties();
	
	static {
		
		try {
			
			FileInputStream file= new FileInputStream("I:\\Automation\\saucedemo\\src\\test\\resources\\config.properties");
			prop.load(file);
			file.close();
			
		}catch(Exception e){
			e.printStackTrace();
			
		}
		
	
		
	}
	
        public static String getProperty(String key) {
		
		return prop.getProperty(key);
	}
	
	

}
