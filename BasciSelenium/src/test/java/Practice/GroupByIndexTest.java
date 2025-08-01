package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class GroupByIndexTest{

	@Test
	public void m2() {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		   driver.manage().window().maximize();
		   
		   driver.findElement(By.xpath("(//a[@class='_1ch8e_'])[3]")).click();

	}

}
