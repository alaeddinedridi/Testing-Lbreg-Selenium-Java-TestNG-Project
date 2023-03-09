package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class WifiBandPage extends BaseClass{
	private WebDriver driver;
	private By wifiSSID = By.id("wifi_private_ssid");
	private By wifiPassword = By.id("wifi_private_securitykey");
	private By seperateBand = By.id("wifi_private_different_ssid");
	private By advancedParamsLink = By.id("advanced_parameters_link");
	private By securityType = By.id("wifi_private_securitytype");
	private By radioChannel = By.id("wifi_private_radiochannel_mode");
	private By standardMode = By.id("wifi_private_mode24");
	private By WPS = By.id("wifi_private_wps_enable");
	private By save = By.id("save");
	
	public WifiBandPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void setWifiSSID(String SSID) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement ssidField= wait.until(ExpectedConditions.presenceOfElementLocated(wifiSSID));
		ssidField.clear();
		ssidField.sendKeys(SSID);
	}
	
	public void setWifiPassword(String password) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement passwordField= wait.until(ExpectedConditions.presenceOfElementLocated(wifiPassword));
		passwordField.clear();
		passwordField.sendKeys(password);
		
	}
	
	public void setSeperateBands(String option){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(seperateBand));
		Select select = new Select(selectElement);
		select.selectByValue(option);
    }
	
	public void advancedParams() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(advancedParamsLink)).click(); 
	}
	
	public void setSecurityType(String option) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(securityType));
		Select select = new Select(selectElement);
		select.selectByValue(option);
	}
	
	
	public void setChannel(String option) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(radioChannel));
		Select select = new Select(selectElement);
		select.selectByValue(option);
	}
	
	public void setStandardMode(String option) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(standardMode));
		Select select = new Select(selectElement);
		select.selectByValue(option);
	}
	
	public void setWPS(String option) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(WPS));
		Select select = new Select(selectElement);
		select.selectByValue(option);
	}
	
	public void save() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(save)).click();
	}
	
	
	
}
