package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class WifiBandPage extends BasePage{
	private WebDriver driver;
	private By wifiSSID = By.id("wifi_private_ssid");
	private By wifiPassword = By.id("wifi_private_securitykey");
	private By seperateBand = By.id("wifi_private_different_ssid");
	private By advancedParamsLink = By.id("advanced_parameters_link");
	private By securityType = By.id("wifi_private_securitytype");
	private By radioChannel = By.id("wifi_private_radiochannel_mode");
	private By radio5GChannel = By.id("wifi_private_radiochannel_mode2");
	private By standardMode = By.id("wifi_private_mode24");
	private By standard5GMode = By.id("wifi_private_mode5");
	private By WPS = By.id("wifi_private_wps_enable");
	private By save = By.id("save");
	
	public WifiBandPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void setWifiSSID(String SSID) {
		availableElement(driver,wifiSSID,SSID);
	}
	
	public void setWifiPassword(String password) {
		availableElement(driver,wifiPassword,password);
	}
	
	public void setSeperateBands(String option){
		selectElement(driver,seperateBand,option);
    }
	
	public void advancedParams() {
		clickElement(driver,advancedParamsLink);
	}
	
	public void setSecurityType(String option) {
		selectElement(driver,securityType,option);
	}
	
	
	public void setChannel(String option,String band) {
		WebElement selectElement=null;
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		if (band.equals("5")) {
			selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(radio5GChannel));
		}else if (band.equals("2")) {
			selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(radioChannel));
		}
		
		Select select = new Select(selectElement);
		select.selectByValue(option);
	}
	
	public void setStandardMode(String option,String band) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement=null;
		if (band.equals("5")) {
			selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(standard5GMode));
		}else if (band.equals("2")) {
			selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(standardMode));
		}
		
		Select select = new Select(selectElement);
		select.selectByValue(option);
	}
	
	public void setWPS(String option) {
		selectElement(driver,WPS,option);
	}
	
	public void save() {
		clickElement(driver,save);
	}
	
	
	
}
