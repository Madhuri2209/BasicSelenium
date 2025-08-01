package AdvanceScenarios;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingSVGElements {

	public static void main(String[] args) throws Throwable {
		
		//SVG:---->Scalar Vector Graphics
		//Svg syntax:---->//*[name()='svg' and @AttributeName='AttributeValue']
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.kayak.co.in/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[name()='svg' and @class='ncEv GkgZ-mod-animate']")).click();
	
		driver.findElement(By.xpath("(//*[name()='svg' and @class='ncEv GkgZ-mod-animate'])[2]")).click();
	}
	
}
