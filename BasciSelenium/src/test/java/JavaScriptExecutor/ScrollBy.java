package JavaScriptExecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollBy {

	

	public static void main(String[] args) throws Throwable {
         
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://doodles.google/");
		
		
		              //javascriptexecutor typecasting
		          JavascriptExecutor jcs = (JavascriptExecutor)driver;
		          
		          Thread.sleep(1000);
		          
		          //executescript()
		          jcs.executeScript("window.scrollBy(0,500)");
		          
		
	}

}
