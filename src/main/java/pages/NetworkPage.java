package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BasePage;

public class NetworkPage extends BasePage{

	private WebDriver driver;
	private By board_IP = By.id("dhcpIP");
	private By first_IP = By.id("ipBegin");
	private By last_IP = By.id("ipEnd");
	private By submit = By.id("submit");
	private By confirm = By.id("popup_confirm_mod_submit");
	
	
	public NetworkPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void toFrame(){
		switchToFrame(driver);
	}

	public void setBoardIP(String IP_Addr) {
		availableElement(driver,board_IP,IP_Addr);
		System.out.println("setboardip");
	}
	
	public void setFirstIP(String IP_Addr) {
		availableElement(driver,first_IP,IP_Addr);
	}
	
	public void setLastIP(String IP_Addr) {
		availableElement(driver,last_IP,IP_Addr);
	}
	
	public void save() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(60));
		WebElement elm= wait.until(ExpectedConditions.elementToBeClickable(submit));
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", elm);
//		WebElement btn_confirm = wait.until(ExpectedConditions.elementToBeClickable(confirm));
//		((JavascriptExecutor)driver).executeScript("arguments[0].click();", btn_confirm);
	}
	
}
