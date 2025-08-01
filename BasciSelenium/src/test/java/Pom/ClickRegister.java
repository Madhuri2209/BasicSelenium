package Pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickRegister {

	public static void main(String[] args) {
		
			
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
			
			driver.get("https://demowebshop.tricentis.com/");
	             
		     Home Hp = new Home(driver);
		     Hp.getRegisterButton().click();
		     
		 RegisterPage RP = new RegisterPage(driver);
		 RP.getGenderFemale().click();
		 RP.getFirstName().sendKeys("Madhuri");
		 RP.getLastName().sendKeys("Pasupuleti");
		 RP.getEmail().sendKeys("madhusmiley11@gmail.com");
		 RP.getPassword().sendKeys("Test@123");
		 RP.getConfirmPassword().sendKeys("Test@123");
		 RP.getRegisterBtn().click();
		 
		 Hp.getSearchBox().sendKeys("Book");
		 Hp.getSearchButton().click();
		 
		

	}

}
