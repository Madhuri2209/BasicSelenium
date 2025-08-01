package AdvanceScenarios;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropDownUsingSelectClass {

	public static void main(String[] args) {
		
		  WebDriver driver = new ChromeDriver();
			
			driver.get("https://www.facebook.com");
			driver.manage().window().maximize();
			
			driver.findElement(By.linkText("Create new account")).click();
			
			//selectbyindex----------->index value starts from 0
			
//			WebElement dateList = driver.findElement(By.id("day"));
//				Select select = new Select(dateList);	
				            //SelectByIndex-----> index value starts from 0
			//  select.selectByIndex(13);
			//	select.selectByValue("30");
			//	select.selectByVisibleText("15");
				
//				WebElement monthList = driver.findElement(By.id("month"));
//				Select select1 = new Select(monthList);
			//	select1.selectByIndex(0);
			//	select1.selectByValue("3");
			//	select1.selectByVisibleText("Dec");
				
//				WebElement yearList = driver.findElement(By.id("year"));
//				Select select2 = new Select(yearList);
				//select2.selectByIndex(29);
			//	select2.selectByValue("2010");
				//select2.selectByVisibleText("2015");
//============================================================================================================
				
			//getOptions()---->fetch all the option methods present in the dropdown
		    	   
//		         List<WebElement> allopts1 = select1.getOptions();
//			         for (WebElement opt1 : allopts1) {
//			    	   System.out.println(opt.getText());
			
		    	   
				
			}
	          
	}




