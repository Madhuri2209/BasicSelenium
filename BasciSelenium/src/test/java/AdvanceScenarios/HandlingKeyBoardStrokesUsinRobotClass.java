package AdvanceScenarios;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.awt.peer.RobotPeer;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingKeyBoardStrokesUsinRobotClass {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/v1/");
	      driver.manage().window().maximize();
		
//		driver.get("https://www.flipkart.com");
//		driver.manage().window().maximize();
		
		     //using keys class
		
		//driver.findElement(By.name("q")).sendKeys("puma",Keys.ENTER);
		
		//using robot class
		
//		driver.findElement(By.name("q")).sendKeys("puma");
//		Robot rob = new Robot();
//		rob.keyPress(KeyEvent.VK_ENTER);
		//rob.keyRelease(KeyEvent.VK_ENTER);
	      
	      driver.findElement(By.name("user-name")).sendKeys("madhuri");
	           Robot rob = new Robot();
	           
                rob.keyPress(KeyEvent.VK_CONTROL);
                rob.keyPress(KeyEvent.VK_A);
                rob.keyRelease(KeyEvent.VK_CONTROL);
                rob.keyRelease(KeyEvent.VK_A);
                
                Thread.sleep(1000);
                rob.keyPress(KeyEvent.VK_CONTROL);
                rob.keyPress(KeyEvent.VK_C);
                rob.keyRelease(KeyEvent.VK_CONTROL);
                rob.keyRelease(KeyEvent.VK_C);
                
                Thread.sleep(1000);
                rob.keyPress(KeyEvent.VK_TAB);
                rob.keyRelease(KeyEvent.VK_TAB);
                
                Thread.sleep(1000);
                rob.keyPress(KeyEvent.VK_CONTROL);
                rob.keyPress(KeyEvent.VK_V);
                rob.keyRelease(KeyEvent.VK_CONTROL);
                rob.keyRelease(KeyEvent.VK_V);

}
}
