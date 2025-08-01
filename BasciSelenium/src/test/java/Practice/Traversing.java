package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Traversing {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
//		driver.get("https://www.flipkart.com/");
//		driver.manage().window().maximize();
//		
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("iphone");
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']/../..//div[@class='Nx9bqj _4b5DiR']")).getText();
		//System.out.println(price);
		
		
//		String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Teal, 256 GB)']/../following-sibling::div//div[@class='Nx9bqj _4b5DiR']")).getText();
//		System.out.println(price);
		
		
		//assignment question
		
		driver.get("https://www.prokabaddi.com/standings");
		driver.manage().window().maximize();
//		
//		 String team = driver.findElement(By.xpath("//p[text()='Haryana Steelers']")).getText();
//		 System.out.println(team );
//	
//	     String win = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data matches-won']")).getText();
//	      System.out.println("no.of matches won----->"+ win);
//    
//        String loss = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data matches-lost']")).getText();
//	     System.out.println("no.of matches lose----->"+ loss);
//	   
//	     String scrdiff = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data score-diff']")).getText();
//	      System.out.println("score difference----->"+ scrdiff);
//	   
//	    String point = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/../../../..//div[@class='table-data points']")).getText();
//          System.out.println("no.of points----->"+ point);
        
		
		//traversing with ancestor and descendant
		
		  String won = driver.findElement(By.xpath("//p[text()='Haryana Steelers']/ancestor::div[@class='row-head']/descendant::div[@class='table-data matches-won']")).getText();
      
		  System.out.println("no.of matches won----->"+ won);
		  
		  
	         
	}

}
