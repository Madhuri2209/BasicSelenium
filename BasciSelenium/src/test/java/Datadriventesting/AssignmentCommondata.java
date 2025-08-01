package Datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.math3.geometry.spherical.twod.Edge;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class AssignmentCommondata {

	private static ChromeDriver driver;

	public static void main(String[] args) throws IOException {
		
		WebDriver driver=null;
		
                  
	    FileInputStream fis= new FileInputStream("./src/test/resources/Commondata.properties");
	    
	    Properties pobj= new Properties();
	    
	     pobj.load(fis);
	     
	     String BROWSER  = pobj.getProperty("browser");
         String URL      = pobj.getProperty("url");
         String USERNAME = pobj.getProperty("username");
         String PASSWORD = pobj.getProperty("password");
         
         System.out.println("BROWSER"+" "+BROWSER);
         System.out.println("URL"+" "+URL);
         System.out.println("USERNAME"+" "+USERNAME);
         System.out.println("PASSWORD"+" "+PASSWORD);
         
          if(BROWSER.equals("chrome"))
          {
        	  driver=new ChromeDriver();
        	  System.out.println("chrome");
          }
               else if(BROWSER.equals("edge"))
          {
        	   System.out.println("edge");
                 driver=new EdgeDriver();
          }
               else if(BROWSER.equals("firefox"))
               {
             	   System.out.println("fire");
                      driver=new FirefoxDriver();
               }
               else
               {
            	   System.out.println("invalid browser");
               }
              
                  driver.get(URL);
          
       
         
	}

}
