package JavaScriptExecutor;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollTo {

	public static void main(String[] args) throws Throwable {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://doodles.google/");
		
		            JavascriptExecutor jcs = (JavascriptExecutor)driver;
		            
		            Thread.sleep(2000);
		         //   jcs.executeScript("window.scrollTo(0,500)");
		            
		         //   Thread.sleep(1000);
		        //    jcs.executeScript("window.scrollTo(0,1500)");
		            
		            //extreme bottom scroll
		        jcs.executeScript("window.scrollTo(0,document.body.scrollHeight)");
		        jcs.executeScript("window.scrollTo(0,500)");
		             Thread.sleep(2000);
		        
		            //extreme top scroll
		        jcs.executeScript("window.scrollTo(0,-document.body.scrollHeight)");
		        jcs.executeScript("window.scrollTo(0,1500)");
		        
		        

	}

}
