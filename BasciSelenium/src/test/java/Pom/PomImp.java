package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PomImp {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		
		//implemented using getters
     //	Flipkartpage page = new Flipkartpage(driver);
    //	page.getSearchBar().sendKeys("puma");
    //	page.getSearchIcon().click();
	
	Flipkartpage page = new Flipkartpage(driver);
	page.searchProduct("Nike");
		
	}

}
