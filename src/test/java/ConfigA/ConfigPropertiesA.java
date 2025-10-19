package ConfigA;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

public class ConfigPropertiesA {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\config.properties ");

		Properties prop = new Properties();
		prop.load(file);
		
		String url = prop.getProperty("url");
		String Username = prop.getProperty("Username");
		String Password = prop.getProperty("Password");
		
		System.out.println(url+" "+Username+" "+Password);
		
		Set<Object> keys = prop.keySet();
		System.out.println(keys);
		
		
		
	}

}
