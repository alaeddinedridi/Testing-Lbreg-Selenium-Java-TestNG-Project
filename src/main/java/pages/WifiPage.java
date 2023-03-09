package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class WifiPage extends BaseClass{
	
	private WebDriver driver;
	private By wifiLink = By.id("wifi_accesspointboth_link");
	private By frame = By.id("iframeapp");
	 
	public WifiPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public WifiBandPage configWifi() {
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement iframe= wait.until(ExpectedConditions.presenceOfElementLocated(frame));
		driver.switchTo().frame(iframe);
		wait.until(ExpectedConditions.elementToBeClickable(wifiLink)).click(); 
		return new WifiBandPage(driver);
	}
	

}
