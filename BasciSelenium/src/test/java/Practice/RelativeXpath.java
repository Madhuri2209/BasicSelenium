package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpath {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		

//	    driver.get("https://www.amazon.in/");
//	   driver.manage().window().maximize();
//	   
	   
	// Basic Relative Types Of Xpath:-supports all the Attributes, AttributeName,
			// AttributeValue,html tags and All the visible Text
			// Types:-
			// xpath by Attribute
			// xpath by visibleText
			// xpath by contains Attribute
			// xpath by contains visibleText
			// symbols:-//---->Traversing the entire html doc/Traversing from parent to any child
			// [ ]---->Back Ends'
			// @------>Attribute Symbol(supports only Attribute values)
			// text()---->visibleText(supports only visible text)
			// contains()--->removes space,special charaters and numbers from the path
		
		//Syntax:-1
	   
		//1) Xpath by attribute
		// //html tag[@Attributename='Attribute value']  , @->Search given value only in attribute.
		
		//driver.findElement(By.xpath("//input[@aria-label='Search Amazon.in']")).sendKeys("shoes");
		//driver.findElement(By.xpath("//input[@type='submit']")).click();
	//=====================================================================================================	
		//syntax-2
	   
		// 2) Xpath by VisibleText
	   //   //html tag[text()='Complete_visible_text'] 
	       //text()->It is xpath function which search given value only in visible text. 
	   
		   //driver.findElement(By.xpath("//a[text()='Fashion']")).click();
		
	//=================================================================================================	
		
//		driver.get("https://www.flipkart.com/");
//		driver.manage().window().maximize();
//		
//		driver.findElement(By.cssSelector("[name='q']")).sendKeys("Iphone");
//		driver.findElement(By.cssSelector("[type='submit']")).click();
//		
//		 List<WebElement> iphonenames = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
//		  List<WebElement> iphoneprices = driver.findElements(By.xpath("//div[@class='Nx9bqj _4b5DiR']"));
//		  
//		  System.out.println("iPhones with price less than ₹70,000");
//		  
//		  for (int i = 0; i < iphonenames.size(); i++) {
//			    String name = iphonenames.get(i).getText();
//			    String priceStr = iphoneprices.get(i).getText().replace("₹", "").replace(",", "");
//			    int price = Integer.parseInt(priceStr);
//
//			    if (price < 70000) {
//			        System.out.println(name + " - ₹" + price);
//			    }
//			}

//=======================================================================================================
		
	    //syntax- 3
	  // xpath contains Attribute() ---->remove space,special characters and numbers from the path
		//--------->>>   //htmltag[contains(@AttributeName,'AttributeValue')]
		
	   
   //driver.findElement(By.xpath("//input[contains(@placeholder,'Search Amazon.in')]")).sendKeys("T-shirt");
	   
 //  driver.findElement(By.xpath("//input[contains(@id,'nav-search-submit-button')]")).click();
	   
//   driver.findElement(By.xpath("//input[contains(@class,'attribute')]")).click();
	   
 //===========================================================================================   
       //syntax-4
   // xpath contains visibleText()
	//-------->>>   //htmltag[contains(text(),'visibleText')]
	   
	  // driver.findElement(By.xpath("//a[contains(text(),'Deals')]")).click();
//===========================================================================================   
	}

}


         
