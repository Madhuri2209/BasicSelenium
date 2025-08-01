package Datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Commondata {

	public static void main(String[] args) throws IOException {
		
		     //CREATE OBJ FOR FileInputStream
		    FileInputStream fis= new FileInputStream("./src/test/resources/Commondata.properties");
		    
		    //CREATE OBJ FOR FILE TYPE
		     Properties pobj= new Properties();
		     
		     //LOAD THE FILE
		     pobj.load(fis);
		     
		              //READ THE DATA USING GETPROPERTY()
		               String BROWSER  = pobj.getProperty("browser");
		               String URL      = pobj.getProperty("url");
		               String USERNAME = pobj.getProperty("username");
		               String PASSWORD = pobj.getProperty("password");
		               
		               System.out.println("BROWSER"+" "+BROWSER);
		               System.out.println("URL"+" "+URL);
		               System.out.println("USERNAME"+" "+USERNAME);
		               System.out.println("PASSWORD"+" "+PASSWORD);
		               
	}
	
}
