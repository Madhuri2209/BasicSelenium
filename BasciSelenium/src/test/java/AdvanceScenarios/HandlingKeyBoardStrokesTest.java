package AdvanceScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlingKeyBoardStrokesTest {

	@Test
	public void handling() {
		
      WebDriver driver= new ChromeDriver();
      
      driver.get("https://www.saucedemo.com/v1/");
      driver.manage().window().maximize();
      
      
    //Handling the keyboard keys
    	//* using Keys class----->static in nature
    	//* using Robot class---->Non static in nature
      
    //case1:-
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		WebElement PassWord = driver.findElement(By.name("password"));
		//PassWord.sendKeys("secret_sauce");
	    PassWord.sendKeys(Keys.ENTER);
    		
		//or
      
  	  //  PassWord.sendKeys("secret_sauce",Keys.ENTER);	
      
      
        //or
      
    //case2:-
//    		driver.findElement(By.name("user-name")).sendKeys("standard_user");
//    		driver.findElement(By.name("password")).sendKeys("secret_sauce",Keys.ENTER);
      
    //case3:-
//		WebElement USERNAME = driver.findElement(By.name("user-name"));
//		USERNAME.sendKeys("standard_user");
//		USERNAME.sendKeys(Keys.TAB,"secret_sauce",Keys.ENTER);
		
    //case4:-
//		driver.findElement(By.name("user-name")).sendKeys("standard_user",Keys.TAB,"secret_sauce",Keys.ENTER);
      
      
      
//     WebElement USERNAME = driver.findElement(By.id("user-name"));
//     USERNAME.sendKeys("madhu",Keys.CONTROL+"a");
//     USERNAME.sendKeys(Keys.CONTROL+"c");
//     USERNAME.sendKeys(Keys.TAB,Keys.CONTROL+"v");
     
     
	}

}
