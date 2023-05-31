package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class WifiPage extends BasePage{
	
	private WebDriver driver;
	private By wifiBothLink = By.id("wifi_accesspointboth_link");
	private By wifi2GLink = By.id("wifi_accesspoint24_link");
	private By wifi5GLink = By.id("wifi_accesspoint5_link");
	private By wifiGuestLink = By.id("wifi_accesspointguest_link");
	private By frame = By.id("iframeapp");

	
	public WifiPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public WifiBandPage configWifi2G(String linkType) {
		
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(40));
//		WebElement iframe= wait.until(ExpectedConditions.presenceOfElementLocated(frame));
//		driver.switchTo().frame(iframe);
		if (linkType.equals("both")) {
			clickElement(driver, wifiBothLink,"normal");
		}else if (linkType.equals("2")) {
			clickElement(driver, wifi2GLink,"normal");
		}
		
		return new WifiBandPage(driver);
		
	}
	
	public WifiBandPage configWifi5G() {
		clickElement(driver, wifi5GLink,"normal");
		return new WifiBandPage(driver);
	}
	
	public WifiBandPage configWifiGuest() {
		clickElement(driver, wifiGuestLink,"normal");
		return new WifiBandPage(driver);
	}
	
	public void toFrame(){
		switchToFrame(driver);
	}
}
