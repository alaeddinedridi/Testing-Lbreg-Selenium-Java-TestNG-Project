package base;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.NetworkPage;

public class BasePage {

	private WebDriver driver;
    protected NetworkPage networkPage;
    private By right_arrow = By.xpath("//div[contains(@class, 'navarrow right')]");
    private By left_arrow = By.xpath("//div[contains(@class, 'navarrow left')]");
    private By frame= By.id("iframeapp");
    
    
//    protected boolean isLoading(WebDriver driver, By locator){
//    	WebElement elm = driver.findElement(locator);
//    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
//    	wait.until(ExpectedConditions.visibilityOf(elm));
//    	System.out.println("loading");
//		wait.until(ExpectedConditions.invisibilityOf(elm));
//		System.out.println("loaded");
//		return true;
//    }
    
    
	protected WebElement clickElement(WebDriver driver, By locator,String method){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement elm= wait.until(ExpectedConditions.elementToBeClickable(locator));
		if (method == "normal") {
			elm.click();
		}
		else if (method == "js") {
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", elm);
		}
        return elm;
    }
	
	protected WebElement clickElement(WebDriver driver, WebElement element,String method){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement elm= wait.until(ExpectedConditions.elementToBeClickable(element));
		if (method == "normal") {
			elm.click();
		}
		else if (method == "js") {
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", elm);
		}
        return elm;
    }
	
	protected WebElement availableElement(WebDriver driver,By locator, String value){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement elm = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
		
		if (value!= "none") {
			new Actions(driver)
	        .click(elm)
	        .perform();
			System.out.println("going to clear element");
			elm.clear();
			System.out.println("going to set new value");
			elm.sendKeys(value);
			System.out.println("new value is set");
		}
		
		return elm;
    }
	
	protected void selectElement(WebDriver driver,By locator, String option){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		Select select = new Select(selectElement);
		System.out.println("these are the items of the list : "+select.getOptions());
		select.selectByValue(option);
	}
	
	protected String getSelectedElement(WebDriver driver,By locator) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		Select select = new Select(selectElement);
		return select.getFirstSelectedOption().getAttribute("value");
	}
	
	public void nextSlide(WebDriver driver) {
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		 wait.until(ExpectedConditions.elementToBeClickable(right_arrow)).click(); 
	}
	
	public void previousSlide(WebDriver driver) {
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		 wait.until(ExpectedConditions.elementToBeClickable(left_arrow)).click(); 
	}
	
	
	public void switchToFrame(WebDriver driver) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement iframe= wait.until(ExpectedConditions.presenceOfElementLocated(frame));
		driver.switchTo().frame(iframe);
	}
	
	
}