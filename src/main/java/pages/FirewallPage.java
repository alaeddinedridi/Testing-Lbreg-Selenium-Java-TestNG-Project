package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import base.BasePage;

public class FirewallPage extends BasePage{
	private WebDriver driver;
	By customRadioBtn = By.id("security_Custom");
	By saveLevelBtn = By.xpath("//input[@id='submit']");
	
	public FirewallPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void toFrame(){
		switchToFrame(driver);
	}
	
	public void chooseSecurityLevel(String FWLevel) {
		new Actions(driver).moveToElement(availableElement(driver,customRadioBtn,"none")).click().build().perform();
	}
	
	public void saveSecLevel() {
		clickElement(driver, saveLevelBtn);
	}
}
