package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	WebDriver driver;
	
	 public RegisterPage(WebDriver driver){
		 this.driver=driver;
		 PageFactory.initElements(driver,this);
		 

}
	@FindBy(id="gender-female") 
	private WebElement genderFemale;
	
	@FindBy(id="FirstName")
	private WebElement firstName;
	
	@FindBy(id="LastName")
	private WebElement lastName;
	
	@FindBy(id="Email")
	private WebElement email;
	
	@FindBy(id="Password")
	private  WebElement password;
	
	@FindBy(id="ConfirmPassword")
	private WebElement confirmPassword;
	 
	@FindBy(id="register-button")
	private WebElement registerBtn;

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getGenderFemale() {
		return genderFemale;
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getConfirmPassword() {
		return confirmPassword;
	}

	public WebElement getRegisterBtn() {
		return registerBtn;
	}

	 
}