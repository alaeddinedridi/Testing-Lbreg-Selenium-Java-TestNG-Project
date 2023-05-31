package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class RemoteAccessPage extends BasePage{
	private WebDriver driver;
	
	private By enableCheckbox = By.id("admin_true");
	private By login = By.id("login");
	private By password = By.id("remote_password");
	private By port = By.id("port");
	private By submit = By.id("submit");
	
	public RemoteAccessPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void EnableRemoteAccess(){
		clickElement(driver, enableCheckbox,"normal");
	}
	
	public void enterUser(String user) {
		availableElement(driver, login, user);
	}
	
	public void enterPassword(String pass) {
		availableElement(driver, password, pass);
	}
	
	public void enterPort(String port) {
		availableElement(driver, this.port, port);
	}
	
	public void create() {
		clickElement(driver, submit,"normal");
	}
	
	public void toFrame(){
		switchToFrame(driver);
	}
}
