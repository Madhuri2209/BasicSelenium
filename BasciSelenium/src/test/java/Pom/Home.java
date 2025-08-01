package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {
	
	WebDriver driver;
	
	 public Home(WebDriver driver){
		 this.driver=driver;
		 PageFactory.initElements(driver,this);
	 }
     @FindBy(linkText = "Register")
	private WebElement registerButton;
	
     @FindBy(id="small-searchterms")
	private WebElement searchBox;
	
     @FindBy(css="input.button-1 search-box-button")
	private WebElement searchButton;
	
	//private WebElement logoutButton;

	public WebElement getRegisterButton() {
		return registerButton;
	}

	public WebElement getSearchBox() {
		return searchBox;
	}

	public WebElement getSearchButton() {
		return searchButton;
	}

	//public WebElement getLogoutButton() {
	//	return logoutButton;
	}


