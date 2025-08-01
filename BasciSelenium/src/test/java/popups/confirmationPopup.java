package popups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class confirmationPopup {

	public static void main(String[] args) throws Throwable {
           
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  
		  driver.get("https://demo.guru99.com/test/delete_customer.php");
		  
		                 WebElement customerID = driver.findElement(By.name("cusid"));
		                 customerID.sendKeys("999999");
		                 
		                 WebElement submitBTN = driver.findElement(By.name("submit"));
		                 submitBTN.click();
		                 
		              Alert ale = driver.switchTo().alert();
		              Thread.sleep(10);
		              ale.dismiss();
		                          
	}

}
