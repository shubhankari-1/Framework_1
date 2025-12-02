package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class DataFromProperty {
    private static Properties prop;
    
    //Load properties file
    public static void loadProperties() {
    	FileInputStream fis;
		try {
			fis = new FileInputStream("C:\\Users\\Shubhankari Dash\\eclipse-workspace\\BasicSelenium\\FoodOrdering\\src\\test\\resources\\data.properties");
			prop = new Properties();
			prop.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
		}
    }										
    public static String getProperty(String key) {
    	if(prop == null) {
    		loadProperties();
    	}
    	return prop.getProperty(key);
    }
	
}
