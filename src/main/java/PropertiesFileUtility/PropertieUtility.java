package PropertiesFileUtility;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertieUtility {
	public String getDataFromPropertieUtiltiy(String key) throws IOException
	{
		 
	FileInputStream fis= new FileInputStream("C:\\Users\\admin\\eclipse-workspace\\Advancesele\\data\\Logindata.properties");
	Properties prop= new Properties();
	prop.load(fis);
	String value=prop.getProperty(key);
	return value;

	}
}

