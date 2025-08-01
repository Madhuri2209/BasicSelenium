package takeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class PracticeScreenshot {

	public static void main(String[] args) throws IOException {
	
		  WebDriver driver= new ChromeDriver();
	         driver.manage().window().maximize();
	         
	         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		     driver.get("https://www.flipkart.com/");
		             WebElement img = driver.findElement(By.xpath("//div[@class='_3sdu8W emupdz']"));
		
		             File temp = img.getScreenshotAs(OutputType.FILE);
	                    File location  = new File("./screenshot/img.png");
	                    
	                    FileHandler.copy(temp, location);
		
		
		
		
		
	}
	
	

}
