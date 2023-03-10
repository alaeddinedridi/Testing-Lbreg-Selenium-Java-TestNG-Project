package base;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.NetworkPage;

public class BasePage {

	private WebDriver driver;
    protected NetworkPage networkPage;

    
	protected void clickElement(WebDriver driver, By locator){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
        driver.findElement(locator).click();
    }
	
	protected void availableElement(WebDriver driver,By locator, String value){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		WebElement elm = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		elm.clear();
		elm.sendKeys(value);
    }
	
	protected void selectElement(WebDriver driver,By locator, String option){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		Select select = new Select(selectElement);
		select.selectByValue(option);
	}
	
}
