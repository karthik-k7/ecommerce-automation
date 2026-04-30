package utills;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	
	static Properties prop = new Properties();
	
	public static void loadConfig() {
		
		try {
			
			InputStream is = ConfigReader.class
					.getClassLoader()
					.getResourceAsStream("config/config.properties");
			
			if(is==null) {
				throw new RuntimeException("Config file Not Fond!");
			}
			prop.load(is);
			System.out.println("Config Loaded Successfully");
		} 
		catch (IOException e) {
			
			e.printStackTrace();
		}
	}
	
	public static String getProperty(String key) {
		
		return prop.getProperty(key);
	}

}
