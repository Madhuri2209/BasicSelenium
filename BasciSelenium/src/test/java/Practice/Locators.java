package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://www.saucedemo.com/v1/" );
		driver.manage().window().maximize();
		
		// locator 1:-id()
		// syntax:- AttributeName="AttributeVAlue"
	              //driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
	             //driver.findElement(By.id("password")).sendKeys("secret_sauce");
		
	             // driver.findElement(By.id("login-button")).click();
//=========================================================================================
	 // locator 2:- name()
	// syntax:- AttributeName="AttributeVAlue"
	            // driver.findElement(By.name("user-name")).sendKeys("standard_user");
                //driver.findElement(By.name("password")).sendKeys("secret_sauce");
               //driver.findElement(By.className("btn_action")).click();
//=======================================================================================	
		//locator 3:- className()
	   // syntax:- AttributeName="AttributeVAlue"
		
				//driver.findElement(By.className("btn_action")).click();
//=============================================================================================
		//locator4:- linkText()
	    //syntax:-  >visibleText<
	//driver.get("https://www.ajio.com/");
	//driver.manage().window().maximize();
	//driver.findElement(By.linkText("WOMEN")).click();
//============================================================================================	
       //locator 5:-partial linktext
	
	//driver.findElement(By.partialLinkText("Deals")).click();
	
//==========================================================================================
		//locator 6:- css selector
		//Syntax-1:-[AttributeName='AttributeValue];
	//driver.findElement(By.cssSelector("[type='text']")).sendKeys("standard_user");
	
	//Syntax-2:- htmlTag[AttributeName='AttributeValue];
	//driver.findElement(By.cssSelector("input[data-test='password']")).sendKeys("secret_sauce");
	
	//syntax-3:-supports only id attribute
		// #---->indicate shortcut in cssselector
		//#AttributeValue
		
		//driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");
		
	//syntax-4:-supports only id attribute
		//htmltag#AttributeValue
		
		//driver.findElement(By.cssSelector("input#password")).sendKeys("secret_sauce");
		
	//syntax-5:-supports only class attribute
		// .--->indicate shortcut in cssselector
		//.AttributeValue
		
		//driver.findElement(By.cssSelector(".btn_action")).click();
		
    //syntax-6:-supports only class attribute
		//htmltag.AttributeValue
		
	//	driver.findElement(By.cssSelector("input.btn_action")).click();
		
//==========================================================================================
	}

}
