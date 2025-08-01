package AdvanceScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollActions {

	public static void main(String[] args) throws Throwable {
  
		//Scroll By Amount
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		
//		driver.get("https://www.w3schools.com/howto/howto_css_menu_horizontal_scroll.asp");	
//		
//		 WebElement scrollContainer = driver.findElement(By.xpath("//div[@class='menu']"));
		 
		Actions act = new Actions(driver);
		
		//vertical scroll
		
		//scroll down
		
	//	act.scrollByAmount(0, 300).perform();
		
	//	Thread.sleep(2000);
		
		//scrollup
		
	//	act.scrollByAmount(0, -300).perform();
		
	//    WebElement googleLink = driver.findElement(By.xpath("//a[text()='Google+']"));
	    
	//    act.scrollToElement(googleLink).perform();
		
		//(horizontal scroll)

		 // Scroll right 
       // act.scrollByAmount(300, 0).perform();   // X=+300 scrolls right

       // Thread.sleep(2000);

         // Scroll left
     //   act.scrollByAmount(-300, 0).perform();  // X=-300 scrolls left

      //  Thread.sleep(2000);
	}

}
