package AdvanceScenarios;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class handlingdropdownUsingRobotClass {

	public static void main(String[] args) throws Throwable {
		
        WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		
		driver.findElement(By.linkText("Create new account")).click();
		
		WebElement datelist = driver.findElement(By.id("day"));
		datelist.click();
		          Robot rob = new Robot();
                 rob.keyPress(KeyEvent.VK_UP);
                 rob.keyRelease(KeyEvent.VK_UP);
                 
                 rob.keyPress(KeyEvent.VK_UP);
                 rob.keyRelease(KeyEvent.VK_UP);
                 
                 rob.keyPress(KeyEvent.VK_UP);
                 rob.keyRelease(KeyEvent.VK_UP);
                 
         WebElement monthlist = driver.findElement(By.id("month"));
         monthlist.click();
         		       Robot rob1 = new Robot();
                       rob1.keyPress(KeyEvent.VK_DOWN);
                       rob1.keyRelease(KeyEvent.VK_DOWN);
                 
                 
                 
                 
	
	}

}
