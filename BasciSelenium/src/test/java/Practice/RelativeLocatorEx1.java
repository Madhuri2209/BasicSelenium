package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLocatorEx1 {

	public static void main(String[] args) {
		 
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		
		//Relative Locator
 		  // *above()
 		  // *below()
 		  // *toLeftOf()
 		  // *toRightOf()
 		  // *near()
  
	 //near():- driver.findElement(RelativeLocator.with(By.tagName(" ").near(ref);
		
//		WebElement ele = driver.findElement(By.xpath("//input[@value='Search store']"));
//		driver.findElement(RelativeLocator.with(By.tagName("input")).near(ele)).click();
		
		
//		  WebElement Search = driver.findElement(By.xpath("//input[@type='submit']"));
//		  driver.findElement(RelativeLocator.with(By.tagName("input")).near(Search)).sendKeys("Book");
		
	// *toRightOf()
		
//		WebElement ref = driver.findElement(By.xpath("//input[@type='text']"));
//		driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(ref)).click();
		
	// *toLeftOf() 
//		WebElement button = driver.findElement(By.xpath("//input[@type='submit']"));
//		  driver.findElement(RelativeLocator.with(By.tagName("input")).toLeftOf(button)).sendKeys("mobiles");
		
//		//*above()
//		     driver.findElement(By.linkText("Log in")).click();
//		    WebElement loc = driver.findElement(By.name("Password"));
//		    driver.findElement(RelativeLocator.with(By.tagName("input")).above(loc)).sendKeys("madhu@gmail.com");
		    
		//*below()
		    driver.findElement(By.linkText("Log in")).click();
		   WebElement ele = driver.findElement(By.id("Email"));
		   driver.findElement(RelativeLocator.with(By.tagName("input")).below(ele)).sendKeys("mani123");
	}
	
	

}
