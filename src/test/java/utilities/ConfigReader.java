package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	
	
	private static Properties  properties;
	
	public static Properties getProperties()
	{
		try {
            if (properties == null) {
                FileInputStream file =
                        new FileInputStream("src/test/resources/config/config.properties");

                properties = new Properties();
                properties.load(file);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
		
		
		
		
		
		return properties;
	}

}
