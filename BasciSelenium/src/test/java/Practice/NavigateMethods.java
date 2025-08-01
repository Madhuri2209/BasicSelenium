package Practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver= new ChromeDriver();
		//navigate().to() s not recommended n real time
		//driver.navigate().to("https://www.amazon.in");//-->launching an Application
        driver.get("https://www.flipkart.com");
		
		Thread.sleep(1000);
		driver.navigate().back();;//---->navigating to back webpage
		
		Thread.sleep(1000);
		driver.navigate().forward();;//---->navigating to forward webpage
		
		Thread.sleep(1000);
		driver.navigate().refresh();;//---->navigating to refresh webpage
		}

}
