package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorAssign {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
//		driver.findElement(By.cssSelector("[href='/register']")).click();
//	
//		//Register 
//		
//		driver.findElement(By.id("gender-female")).click();
//		driver.findElement(By.id("FirstName")).sendKeys("Madhuri");
//		driver.findElement(By.name("LastName")).sendKeys("Pasupuleti");
//		driver.findElement(By.id("Email")).sendKeys("madhusmiley11@gmail.com");
//		driver.findElement(By.cssSelector("[class='text-box single-line password']")).sendKeys("Chaitra123");
//		driver.findElement(By.name("ConfirmPassword")).sendKeys("Chaitra123");
		//driver.findElement(By.cssSelector("[value='Register']")).click();
		
		//Login 
	          
		driver.findElement(By.linkText("Log in")).click();
		driver.findElement(By.id("Email")).sendKeys("madhusmiley11@gmail.com");
		driver.findElement(By.className("password")).sendKeys("Chaitra123");
		driver.findElement(By.cssSelector("[value='Log in']")).click();
		driver.findElement(By.cssSelector("[href='/books']")).click();
		driver.findElement(By.id("products-orderby")).sendKeys("Price: Low to High");
		driver.findElement(By.cssSelector("[alt='Picture of Computing and Internet']")).click();
		
		//driver.findElement(By.cssSelector("[href='/science']")).click();
		
		driver.findElement(By.id("add-to-cart-button-13")).click();
//		driver.findElement(By.className("cart-label")).click();
		

//		//logout
//		
	//	driver.findElement(By.linkText("Log out")).click();
		
	}

}
