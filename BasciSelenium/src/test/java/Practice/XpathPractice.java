package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathPractice {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
//		driver.get("https://www.flipkart.com/");
//		driver.manage().window().maximize();
		
		         //single attributes
		
	//syntax-1---xpath by attribute
		
		//driver.findElement(By.xpath("//input[@type='text']")).sendKeys("laptop");
		
		driver.get("https://www.amazon.in/");
		   driver.manage().window().maximize();
		   
      //syntax-2----xpath by visible text
		
		//driver.findElement(By.xpath("//a[text()='Sell']")).click();
		
	//syntax-3--------xpath by contains attribute
		
		//driver.findElement(By.xpath("//input[contains(@placeholder,'Search')]")).sendKeys("puma");
		//driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
		
    //syntax-4----------xpath by contains visible text
		
	    //driver.findElement(By.xpath("//a[contains(text(),'Mobiles')]")).click();
		
		            
		//multiple attributes
		
	//syntax-1
		
		//driver.findElement(By.xpath("//input[@type='text' and @name='q']")).sendKeys("bluetooth");
		//driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
	//syntax-2
		
		//driver.findElement(By.xpath("//input[@type='te' or @name='q']")).sendKeys("bluetooth");
		 //driver.findElement(By.xpath("//button[@type='submit']")).click();
		
     //syntax-3
		   
		   //driver.findElement(By.xpath("//a[text()='New Releases' and @class='nav-a  ']")).click();
		   
     //syntax-4
		   
		  //driver.findElement(By.xpath("//a[text()='Flight Bookings' or contains(@href, '/travel/fl')]")).click();
	   
	 //syntax-5
		   
		  // driver.findElement(By.xpath("//a[contains(text(),'Bestsellers' ) and  contains(@class,'na')]")).click();
		   
		   
	}

}
