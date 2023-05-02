package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class RemoteAccessPage extends BasePage{
	private WebDriver driver;
	
	private By enableCheckbox = By.id("admin_true");
	
	public RemoteAccessPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void EnableRemoteAccess(){
		clickElement(driver, enableCheckbox);
	}
	
	public void enterUser() {
		
	}
	
	public void enterPassword() {
			
	}
	
	public void enterPort() {
		
	}
	
}
