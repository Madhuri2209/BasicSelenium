package popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HiddenPopup {

	public static void main(String[] args) {
		
		   
				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				  
				  driver.get("https://www.makemytrip.com/");
				  
				 WebElement closeBTN = driver.findElement(By.xpath("//span[@class='commonModal__close']"));
				 closeBTN.click();
				   WebElement Dep = driver.findElement(By.xpath("//span[text()='Departure']"));
				   Dep.click();
				    WebElement date = driver.findElement(By.xpath("//div[@aria-label='Fri Aug 01 2025']"));
				   date.click();
	}

}
