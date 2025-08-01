package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TraversingTypes {

	public static void main(String[] args) {
	//  /---->Traversing from Parent immd Child
			//  //--->Traversing from parent any child/Traversing entire html tree
			//  /..--->Traversing from child to Parent
			//  @----->Attribute
			//  *----->any htmltag
			//  .----->text()
			//  /following-sibling::htmltag---->Traversing from elder sibling to younger sibling
			//  /preceding-sibling::htmltag---->Traversing from younger sibling to elder sibling
			// /ancestor::htmltag----->Traversing from child to any parent
			// /descendant::htmltag---->Traversing from parent to any child(//)
			// /parent::htmltag---->Traversing from child to Parent(/..)
			//  /child::htmltag---->Traversing from Parent immd Child(/)
		
	WebDriver driver = new  ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		
		driver.findElement(By.xpath("//input[@name='q']")).sendKeys("iphone");
		driver.findElement(By.xpath("//button[@type='submit']")).click();

	

		//Traversing using /.. and //
//		String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 15 (Black, 128 GB)']/../..//div[@class='Nx9bqj _4b5DiR']")).getText();
//        System.out.println(price);

		//Traversing using /parent:: and /child::
//	String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 13 (Midnight, 128 GB)']/parent::div[@class='col col-7-12']/parent::div[@class='yKfJKb row']/child::div[@class='col col-5-12 BfVC2z']/child::div[@class='cN1yYO']/child::div[@class='hl05eU']/child::div[@class='Nx9bqj _4b5DiR']")).getText();
//	System.out.println(price);
	
		//Traversing using /ancestor and /descendant::
//		String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 13 (Midnight, 128 GB)']/ancestor::div[@class='yKfJKb row']/descendant::div[@class='Nx9bqj _4b5DiR']")).getText();
//	System.out.println(price);
	
		//Traversing using /ancestor and //
//	String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 13 (Midnight, 128 GB)']/ancestor::div[@class='yKfJKb row']//div[@class='Nx9bqj _4b5DiR']")).getText();
//	System.out.println(price);
		
		//Traversing using /following-sibling:: and //
//		String price = driver.findElement(By.xpath("//div[text()='Apple iPhone 15 (Black, 128 GB)']/../following-sibling::div//div[@class='Nx9bqj _4b5DiR']")).getText();
//		System.out.println(price);
//	
		String name = driver.findElement(By.xpath("(//div[text()='₹44,999'])/ancestor::div[@class='col col-5-12 BfVC2z']/preceding-sibling::div/div[text()='Apple iPhone 13 (Midnight, 128 GB)']")).getText();
		System.out.println(name);
}

}
