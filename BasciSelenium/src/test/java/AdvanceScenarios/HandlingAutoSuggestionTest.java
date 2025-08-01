package AdvanceScenarios;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingAutoSuggestionTest {
      //pull it
	@Test
	public void handlingAutoSuggestionTest() throws InterruptedException {
		
        WebDriver driver= new ChromeDriver();
		
//		driver.get("https://www.flipkart.com");
//		driver.manage().window().maximize();
		
//		driver.findElement(By.name("q")).sendKeys("Nike");
//			
//			Thread.sleep(1000);
//			List<WebElement> allSugg = driver.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc _3ofZy1']//li"));
//		
//			for (WebElement sugg : allSugg)
//			{
//				System.out.println(sugg.getText());
//				if(sugg.getText().contains("nike running shoes"))
//			
//				{
//					Thread.sleep(1000);
//					sugg.click();
		//		}
		//	}
		
		    driver.get("https://www.amazon.com");
		    driver.manage().window().maximize();
		    
		    driver.findElement(By.xpath("//input[@type='text']")).sendKeys("puma");
		     List<WebElement> allTypes = driver.findElements(By.xpath("(//div[@class='left-pane-results-container'])/li"));
		       
		     for (WebElement all : allTypes) 
		     {
		    	 System.out.println(all.getText());
		    	 if(all.getText().contains("puma sneakers"));
		    	 {
		    		 Thread.sleep(1000);
		    		all.click();
//		    	 }
//				
//			}
        
//            driver.get("https://www.bigbasket.com/");
//            driver.manage().window().maximize();
//            
//            driver.findElement(By.xpath("(//input[@type='text'])[2]")).sendKeys("apples");
//            
//            Thread.sleep(2000);
//            
//           List<WebElement> allapples = driver.findElements(By.xpath("//a[@class='QuickSearch___StyledLink-sc-rtz2vl-5 tbQBF']"));
//           System.out.println("total suggestions--------->" + allapples.size());
//           
//           Thread.sleep(2000);
//           
//           for (WebElement apple : allapples)
//           {
//        	   
//        	   System.out.println(apple.getText());
//        	   
//               if(apple.getText().contains("Apple - Royal Gala, Regular"))
//        	   {
//        		   apple.click();
//        	   
           }
           
			
		}
	}
}

	
