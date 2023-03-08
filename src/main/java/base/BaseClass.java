package base;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.LoginPage;
import pages.NetworkPage;

public class BaseClass {

	private WebDriver driver;
    protected NetworkPage networkPage;


    
	protected void clickElement(By locator){
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
//		wait.until(ExpectedConditions.elementToBeClickable(locator));
//        driver.findElement(locator).click();
    }
	
	protected void availableElement(By locator, String value){
		System.out.println("inside available elem:"+locator);
		
//		System.out.println("before wait");
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
//		WebElement elm = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
//		elm.sendKeys(value);
//		System.out.println("after wait");
//		driver.findElement(locator).sendKeys(value);
//		System.out.println("after send keys");
    }
	
}
