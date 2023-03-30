package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import base.BasePage;

public class FirewallPage extends BasePage{
	private WebDriver driver;
	By customRadioBtn = By.id("security_Custom");
	By saveLevelBtn = By.xpath("//input[@id='submit']");
	By customRulesLink = By.id("customLink");
	By returnBtn = By.id("app_close");
	
	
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
		clickElement(driver, returnBtn);
//		new Actions(driver).moveToElement(availableElement(driver,saveLevelBtn,"none")).click().build().perform();
	}
	
	public void accessRulesPage() {
		clickElement(driver, customRulesLink);
//		try {
//			Thread.sleep(3000);
//			new Actions(driver).moveToElement(availableElement(driver,customRulesLink,"none")).click().build().perform();
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
		
	}
	
	public void goBack() {
		clickElement(driver, returnBtn);
	}
}
