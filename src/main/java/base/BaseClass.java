package base;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.LoginPage;
import pages.NetworkPage;

public class BaseClass {

	private WebDriver driver;
    protected NetworkPage networkPage;


	public void setUp(WebDriver driver){
    	this.driver=driver;
    }
    

    public LoginPage goToLoginPage(){
        driver.get("http://192.168.1.1/");
        System.out.println("go to url");
        return new LoginPage(driver);
    }
    

	public void tearDown(){
        driver.quit();
    }
    
	protected void clickElement(By locator){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
        driver.findElement(locator).click();
    }
	
}
