package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByMultipleAtrribute {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		 driver.get("https://www.amazon.in/");
		   driver.manage().window().maximize();
		   
//			AND               OR
//	     F  F=F          F  F=F
//	     F  T=F          F  T=T
//	     T  F=F          T  F=T
//	     T  T=T		     T  T=T
		   
		//syntax1:- //htmltag[@AttributeName='AttributeValue' and @AttributeName='AttributeValue')]
		   
	//driver.findElement(By.xpath("//input[@type='text'  and  @name='field-keywords']")).sendKeys("nike");
//======================================================================================================	   
	 //syntax-2 :-//htmltag[@AttributeName='AttributeValue' or @AttributeName='AttributeValue')]
		   
		//driver.findElement(By.xpath("//input[@type='te'  or  @name='field-keywords']")).sendKeys("nike");
//===================================================================================================
		   
	 //syntax-3:-//htmltag[text()='visibleText' and @AttributeName='AttributeValue']
		   
		// driver.findElement(By.xpath("//a[@href='/minitv?ref_=nav_avod_desktop_topnav' and text()='MX Player']")).click();
		   
	    //driver.findElement(By.xpath("//a[text()='Bestsellers'  and  @href='/gp/bestsellers/?ref_=nav_cs_bestsellers']")).click();
//=======================================================================================================	   
		  
     //syntax-4:-  //htmltag[text()='AttributeValue' and contains(@AttributeNAme,'AttributeValue']
		   
	   //driver.findElement(By.xpath("//a[text()='MX Player' or contains(@href,'/minitv')]")).click();
//=====================================================================================================
		//syntax-5:- //htmltag[contains(text(),'visibleText' and @AttributeName='AttributeValue')]
		   
		// driver.findElement(By.xpath("//a[contains(text(),'MX') and contains(@href,'/minitv')]")).click();
//==========================================================================================================
	}

}
