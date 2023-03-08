package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseClass;

public class WifiPage extends BaseClass{
	
	private WebDriver driver;
	private By wifi = By.id("wifi_accesspointboth_link");
	 
	public WifiPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public WifiBandPage configWifi() {
		clickElement(wifi);
		return new WifiBandPage(driver);
	}
	

}
