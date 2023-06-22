package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	private WebDriver driver;

    private By passwordField = By.cssSelector("#login_password");
    private By loginButton = By.id("login_save");
    
    
    
	public LoginPage(WebDriver driver) {
		this.driver=driver;
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
	}
	
	 public void setPassword(String password){ 
		 System.out.println("this is the pass : "+password);
		 
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		 WebElement psw= wait.until(ExpectedConditions.presenceOfElementLocated(passwordField));
		 psw.sendKeys(password);
		 System.out.println("after pass");
	 }
	 
	 public FavoritesPage clickLoginButton(){
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		 wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click(); 
		 return new FavoritesPage(driver);
	 }
}
