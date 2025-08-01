package AdvanceScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingdropdownUsingKeysClass {

	public static void main(String[] args) throws Throwable {
		
		         //Approaches 
				//*USing KeyBoardStrokes --->keysclass and RobotClass
				//*Using SelectClass
				//*Using WEbElements
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
    driver.findElement(By.linkText("Create new account")).click();
		
		WebElement dateList = driver.findElement(By.id("day"));
		dateList.click();
		dateList.sendKeys(Keys.ARROW_DOWN);
		dateList.sendKeys(Keys.ARROW_DOWN);
		
     WebElement monthList = driver.findElement(By.id("month"));
		monthList.click();
		Thread.sleep(2000);
		
		monthList.sendKeys(Keys.ARROW_UP);
		Thread.sleep(1000);
		monthList.sendKeys(Keys.ARROW_UP);
		Thread.sleep(1000);
        monthList.sendKeys(Keys.ARROW_UP);

	}

}
