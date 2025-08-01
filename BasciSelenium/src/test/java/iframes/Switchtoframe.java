package iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Switchtoframe {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Frames.html");
		driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            
		//  driver.switchTo().frame(0);//using index
		 
		  //driver.switchTo().frame("SingleFrame");//using name
		  
		  WebElement frame = driver.findElement(By.xpath("//iframe[@id='singleframe']"));//using webelement
		  driver.switchTo().frame(frame);
		  
		   WebElement input = driver.findElement(By.xpath("//input[@type='text']"));
		   input.sendKeys("123456");
		   
		   driver.switchTo().parentFrame();
		   
		 WebElement HomeBtn = driver.findElement(By.linkText("Iframe with in an Iframe"));
		 HomeBtn.click();
		 
		   
		   
	}

}
