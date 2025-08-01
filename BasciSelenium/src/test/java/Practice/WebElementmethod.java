package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByLinkText;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementmethod {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		//driver.get("https://www.flipkart.com");
	 //method:-1 and 2 sendkeys(),click()
//		
//		driver.findElement(By.name("q")).sendKeys("wrogn");
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//==================================================================================================
		
	// method3:-submit()
//		WebElement search = driver.findElement(By.name("q"));
//		search.sendKeys("wrogn");
//		search.submit();
//====================================================================================================		
   // method4:-clear()
//	    driver.get("https://www.saucedemo.com/v1/");
//	 
//	     WebElement name = driver.findElement(By.id("user-name"));
//		  name.sendKeys("madhu");
//		  name.clear();
//		  name.sendKeys("standard_user");
//============================================================================================	
		
	//methods 5,6,7:-isDisplayed(),isEnabled(),isSelected()
		  
//		driver.get("https://www.facebook.com");
//		WebElement fblogo = driver.findElement(By.xpath("//img[contains(@class,'fb')]"));
//		if(fblogo.isDisplayed())
//		{
//			System.out.println("logo is displayed");
//		}
//		else
//		{
//			System.out.println("not displayed");
//			
//		}
//		 WebElement ele = driver.findElement(By.xpath("//a[text()='Create new account']"));
//		 
//		 if(ele.isEnabled())
//		 {
//			 ele.click();
//		 }
//		 else
//		 {
//			 System.out.println("element is not enable");
//		 }
//			 
//		WebElement radiobut = driver.findElement(By.xpath("//input[@value='1']"));
//		radiobut.click();
//		if(radiobut.isSelected())
//		{
//	System.out.println("element is  selected");
//		}
//		else
//		{
//			System.out.println("element is not selected");
		
//=============================================================================================	
	//methods 8,9,10:-getLocation(),getSize(),getRect()
		  
//	    driver.get("https://www.facebook.com");
//		WebElement ele = driver.findElement(By.linkText("తెలుగు"));
//		
//		System.out.println(ele.getLocation().getX());
//		System.out.println(ele.getLocation().getY());
//		
//		System.out.println(ele.getSize().getHeight());
//		System.out.println(ele.getSize().getWidth());
//
//		System.out.println(ele.getRect().getX());
//		System.out.println(ele.getRect().getY());
//		System.out.println(ele.getRect().getHeight());
//		System.out.println(ele.getRect().getWidth());
		
//============================================================================================
	//method11:-getTagName()
		
		//driver.get("https://www.facebook.com");
//		String tagname = driver.findElement(By.linkText("Log in")).getTagName();
//            System.out.println(tagname );
//=============================================================================================	
   //methods12,13,14:-getAttribute(),getDomAttribute(),getDomProperty()
		
//		driver.get("https://www.facebook.com");
//	  WebElement logo = driver.findElement(By.xpath("//img[@alt='Facebook']"));
//	  System.out.println(logo.getAttribute("class"));
//	  System.out.println(logo.getDomAttribute("src"));
		
//				driver.get("https://www.flipkart.com");
//		WebElement ele = driver.findElement(By.xpath("//span[.='Grocery']"));
//		//WebElement ele = driver.findElement(By.xpath("//span[.='Mobiles']"));
//		System.out.println(ele.getDomProperty("clientHeight"));
//==================================================================================================
		
    //method15:-getCssValue
//		System.out.println(ele.getCssValue("font-size"));
//		System.out.println(ele.getCssValue("color"));
	
//==================================================================================================
	//method16,17:-getAccessibleName(),getAriaRole()
		
	
		driver.get("https://www.amazon.in");
//		    WebElement name = driver.findElement(By.id("twotabsearchtextbox"));
//		    System.out.println(name.getAccessibleName());
//		    System.out.println(name.getAriaRole());
//		    
//		 WebElement ele1 = driver.findElement(By.cssSelector("[href='/minitv?ref_=nav_avod_desktop_topnav']"));
//	            System.out.println(ele1.getAccessibleName());
//	            System.out.println(ele1.getAriaRole());
//==========================================================================================================		
	//method18:-getText()
		
		 driver.findElement(By.name("field-keywords")).sendKeys("pumaTshirt");
			 driver.findElement(By.cssSelector("[type=\"submit\"]")).click();
		
		  String price = driver.findElement(By.xpath("//span[@class='a-price-whole'][1]")).getText();
		  System.out.println(price);
		
		
		}
	}


