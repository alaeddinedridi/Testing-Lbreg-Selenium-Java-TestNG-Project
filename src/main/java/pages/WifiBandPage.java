package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class WifiBandPage extends BasePage{
	private WebDriver driver;
//	private By wifiSSID = By.xpath("//*[@id=\"wifi_private_ssid\"]");
	private By wifiSSID = By.id("wifi_private_ssid");
	private By wifiGuestSSID = By.id("wifi_guest_ssid"); 
	private By wifiGuestDuration = By.id("wifi_guest_duration");
	private By wifiGuestEnable = By.id("wifi_guest_activation_id_1");
	private By wifiPassword = By.id("wifi_private_securitykey");
	private By wifiGuestPassword = By.id("wifi_guest_securitykey");
	private By seperateBand = By.id("wifi_private_different_ssid");
	private By advancedParamsLink = By.id("advanced_parameters_link");
	private By securityType = By.id("wifi_private_securitytype");
	private By guestsecurityType = By.id("wifi_guest_securitytype");
	private By radioChannel = By.id("wifi_private_radiochannel_mode");
	private By radio5GChannel = By.id("wifi_private_radiochannel_mode2");
	private By standardMode = By.id("wifi_private_mode24");
	private By standard5GMode = By.id("wifi_private_mode5");
	private By WPS = By.id("wifi_private_wps_enable");
	private By save = By.id("save");
	private By returnBtn = By.id("app_close");
	private WebElement WifiSSIDElement;
	private WebElement WifiPasswordElement;
	private WebElement WifiSecTypeElement;
	private WebElement WifiChannelElement;
	private WebElement WifiStandardElement;
	private WebElement WifiWPSElement;
	private WebElement WifiDurationElement;
	private By confirmGuest = By.id("popup_guest_confirm_submit");
	private By confirmWifi = By.id("popup_confirm_submit");
	
	
	public WifiBandPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void enableGuestWifi() {
		clickElement(driver, wifiGuestEnable,"js");
	}
	
	public boolean isGuestWifiEnabled() {
		return true;
	}
	
	public void setGuestWifiDuration(String option) {
		selectElement(driver, wifiGuestDuration, option);
	}
	
	public void setWifiSSID(String SSID,String wifi) {
		if (wifi.equals("guest")) {
			availableElement(driver,wifiGuestSSID,SSID);
		}else if (wifi.equals("2G")) {
			availableElement(driver,wifiSSID,SSID);
				
		}else if (wifi.equals("5G")) {
			availableElement(driver,wifiSSID,SSID);
		}
		
	}
	
	public String getWifiGuestDuration() {
		WifiDurationElement= availableElement(driver,wifiGuestDuration,"none");
		return WifiDurationElement.getAttribute("value");
	}
	
	public String getWifiSSID(String wifi) {
		if (wifi.equals("guest")) {
			WifiSSIDElement = availableElement(driver,wifiGuestSSID,"none");
		}else {
			WifiSSIDElement = availableElement(driver,wifiSSID,"none");
		}
		
		return WifiSSIDElement.getAttribute("value");
	}
	
	public void setWifiPassword(String password,String wifi) {
		if (wifi.equals("guest")) {
			this.WifiPasswordElement= availableElement(driver,wifiGuestPassword,password);
		}else if (wifi.equals("2G")) {
			this.WifiPasswordElement = availableElement(driver,wifiPassword,password);
		}else if (wifi.equals("5G")) {
			this.WifiPasswordElement = availableElement(driver,wifiPassword,password);
		}
		
	}
	
	public String getWifiPassword(String wifi) {
		if (wifi.equals("guest")) {
			WifiPasswordElement = availableElement(driver,wifiGuestPassword,"none");
		}else {
			WifiPasswordElement = availableElement(driver,wifiPassword,"none");
		}
		
		return WifiPasswordElement.getAttribute("value");
	}
	
	public void setSeperateBands(String option){
		selectElement(driver,seperateBand,option);
    }
	
	public void advancedParams() {
		clickElement(driver,advancedParamsLink,"js");
	}
	
	public void setSecurityType(String option,String wifi) {
		
		if (wifi.equals("guest")) {
			selectElement(driver,guestsecurityType,option);
			
		}else if (wifi.equals("2G")) {
			selectElement(driver,securityType,option);
		
		}else if (wifi.equals("5G")) {
			selectElement(driver,securityType,option);
		
		}
		
	}
	
	public void saveWithPopup(String wifi) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(60));
		WebElement elm= wait.until(ExpectedConditions.elementToBeClickable(save));
		if (elm.isEnabled()) {
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", elm);			
		}else {
			System.out.println("elm not enabled");
		}
		
		WebElement btn_confirm;
		if (wifi.equals("guest")) {
			btn_confirm = wait.until(ExpectedConditions.elementToBeClickable(confirmGuest));
		}else {
			btn_confirm = wait.until(ExpectedConditions.elementToBeClickable(confirmWifi));
		}
		
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", btn_confirm);
	}
	
	public String getSecurityType(String wifi) {
		
		if (wifi.equals("guest")) {
			WifiSecTypeElement = availableElement(driver,guestsecurityType,"none");
		}else if (wifi.equals("2G")) {
			WifiSecTypeElement = availableElement(driver,securityType,"none");
		}else if (wifi.equals("5G")) {
			WifiSecTypeElement = availableElement(driver,securityType,"none");
		}
		return WifiSecTypeElement.getAttribute("value");
		
	}
	
	
	public void setChannel(String option,String band) {
		WebElement selectElement=null;
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		if (band.equals("5G")) {
			selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(radio5GChannel));
		}else if (band.equals("2G")) {
			selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(radioChannel));
		}
		
		Select select = new Select(selectElement);
		select.selectByValue(option);
	}
	
	public String getWifiChannel(String band) {
		
		if (band.equals("5G")) {
			WifiChannelElement = availableElement(driver,radio5GChannel,"none");
		}else if (band.equals("2G")) {
			WifiChannelElement = availableElement(driver,radioChannel,"none");
		}
		return WifiChannelElement.getAttribute("value");
	}
	
	public void setStandardMode(String option,String band) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement selectElement=null;
		if (band.equals("5G")) {
			selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(standard5GMode));
		}else if (band.equals("2G")) {
			selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(standardMode));
		}
		
		Select select = new Select(selectElement);
		select.selectByValue(option);
	}
	
	public String getStandardMode(String band) {
		
		if (band.equals("5G")) {
			WifiStandardElement = availableElement(driver,standard5GMode,"none");
		}else if (band.equals("2G")) {
			WifiStandardElement = availableElement(driver,standardMode,"none");
		}
		return WifiStandardElement.getAttribute("value");
	}

	public void setWPS(String option) {
		selectElement(driver,WPS,option);
	}
	
	public String getWPS() {
		WifiWPSElement= availableElement(driver,WPS,"none");
		return WifiWPSElement.getAttribute("value");
	}
	
	public void save() {
		clickElement(driver,save,"js");
	}
	
	public void goBack() {
		clickElement(driver, returnBtn,"js");
	}

	
	
}