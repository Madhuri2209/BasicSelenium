package popups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SimpleAlert {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	        driver.get("https://demowebshop.tricentis.com/login");
	        WebElement SearchBtn = driver.findElement(By.xpath("//input[@class='button-1 search-box-button']"));
                SearchBtn.click();
                
                  Alert alertMsg = driver.switchTo().alert();
                  
                  alertMsg.accept();
	}

}
