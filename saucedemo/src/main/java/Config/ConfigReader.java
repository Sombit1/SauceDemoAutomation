package Config;

import java.io.FileInputStream;
import java.util.Properties;

public final class ConfigReader {
	
	public static Properties properties;
	
	static {
		
		try {
			properties = new Properties();
			String filePath=System.getProperty("user.dir") +"/src/test/resources/config.properties";
			
			FileInputStream file= new FileInputStream(filePath);
			properties.load(file);
			file.close();
			
		}catch(Exception e){
			e.printStackTrace();
			
		}
		
	
		
	}
	
        public static String getProperty(String key) {
		
		return properties.getProperty(key);
	}
	
	

}
