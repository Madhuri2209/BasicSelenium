package popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUploadPopup {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  
		  driver.get("https://www.naukri.com/");
		  
		        WebElement register = driver.findElement(By.linkText("Register"));
		        register.click();
		        
		        Actions act = new Actions(driver);
		                act.sendKeys(Keys.PAGE_DOWN).perform();
		        
		     WebElement EXP = driver.findElement(By.xpath(" //p[text()='  I have work experience (excluding internships)']"));
		                EXP.click();
		                
		     WebElement upload = driver.findElement(By.id("resumeUpload"));
		                upload.sendKeys("C:\\Users\\Madhuri\\Downloads\\Madhuri.Pasupuleti_ Resume.pdf");
		                     
	}

}
