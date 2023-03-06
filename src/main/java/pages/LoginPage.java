package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BaseClass {

	private WebDriver driver;

    private By passwordField = By.id("login_password");
    private By loginButton = By.id("login_save");
    
    
    
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		System.out.println("inside login page");
	}
	
	 public void setPassword(String password){ 
		 clickElement(passwordField);
		 driver.findElement(passwordField).sendKeys(password);
	 }
	 
	 public FavoritesPage clickLoginButton(){
		 clickElement(loginButton);
		 driver.findElement(loginButton).click();
	     return new FavoritesPage(driver);
	 }
}
