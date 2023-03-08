package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BaseClass;

public class WifiBandPage extends BaseClass{
	private WebDriver driver;
	private By wifiSSID = By.id("wifi_accesspointboth_link");
	private By wifiPassword = By.id("wifi_private_securitykey");
	
	
	
	
	
	public WifiBandPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void setWifiSSID(String SSID) {
		availableElement(wifiSSID,SSID);
	}
	
	public void setWifiPassword(String Password) {
		availableElement(wifiPassword,Password);
	}
	
	
	
}
