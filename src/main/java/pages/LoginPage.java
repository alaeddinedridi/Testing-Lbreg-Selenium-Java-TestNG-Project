package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class LoginPage extends BasePage{

	private WebDriver driver;

    private By passwordField = By.id("login_password");
    private By loginButton = By.id("login_save");
    
    
    
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		System.out.println("inside login page");
	}
	
	 public void setPassword(String password){ 
		 System.out.println("this is the pass : "+password);
		 availableElement(driver, passwordField, password);
		
		 System.out.println("after pass");
	 }
	 
	 public FavoritesPage clickLoginButton(){
		 clickElement(driver, loginButton, "normal");
		 return new FavoritesPage(driver);
	 }
}