package Properties;


import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class Writeproperties {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		Properties properties = new Properties();
		
		properties.setProperty("URL", "http://49.249.28.218:8098/");
		properties.setProperty("username", "rmgyantra");
		properties.setProperty("password", "rmgy@9999");
		
		String filepath = System.getProperty("user.dir")+"\\data\\Logindata.properties";
		
		FileOutputStream file= new FileOutputStream(filepath);
	
		properties.store(file,"LoginDetails");
		
		file.close();
		
		System.out.println("properties  have been written into"+filepath);
		
	}

}
