package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	WebDriver driver;
	
   public Homepage(WebDriver driver){
	this.driver = driver;
		
		PageFactory.initElements(driver, this);
		
	}
	 @FindBy(linkText="Register")
      private  WebElement registerButton;
	  
	 @FindBy(linkText = "Log in")
	  private  WebElement Loginbutton;
	  
	 @FindBy(linkText = "Shopping cart")
	  private WebElement shoppingCart;

	public WebElement getRegisterButton() {
		return registerButton;
	}

	public WebElement getLoginbutton() {
		return Loginbutton;
	}

	public WebElement getShoppingCart() {
	return shoppingCart;
	}

}
