package Properties;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Readproperties {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
      
		Properties properties = new Properties();
		
		FileInputStream file = new FileInputStream("./data/Logindata.properties");
		
		properties.load(file);
		
		file.close();
		
		String URL = properties.getProperty("URL");
		String Username = properties.getProperty("username");
		String Password = properties.getProperty("password");
		
		System.out.println(URL+" "+Username+"  "+Password);
	}
}
