package popups;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class promptPopup {

	public static void main(String[] args) throws Throwable {
                 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  
		  driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
		   WebElement clickMeBtn = driver.findElement(By.xpath("//button[@onclick='myPromp()']"));
		             clickMeBtn.click();
		             Alert Alert = driver.switchTo().alert();
		             Thread.sleep(2000);
		             Alert.getText();
		             Thread.sleep(2000);
		             Alert.accept();
		                 
	}
	

	

}
