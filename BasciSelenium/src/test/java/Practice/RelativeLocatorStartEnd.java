package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocatorStartEnd {


	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/ ");
		driver.manage().window().maximize();
		
//		driver.findElement(By.linkText("Log in")).click();
//		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
		//starts-with()
				//syntax1:- //htmltag[starts-with(@AttributeName,'AttributeVAlue')]
				//syntax2:- //htmltag[starts-with(text(),'AttributeVAlue')]
//		
//		String txt = driver.findElement(By.xpath("//span[starts-with(text(),'Login was' )]")).getText();
//             System.out.println(txt);
		
		// ends-with will not support all the elements
 		       // syntax1:- //htmltag[ends-with(@AttributeName='AttributeValue')]
 		       // syntax2:- //htmltag[ends-with(text(),'VisibleText')]
		
     
		
		
		
				
		
				
	}

	
	}


