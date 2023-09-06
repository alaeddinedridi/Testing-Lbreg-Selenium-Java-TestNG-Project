package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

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
		try {
			Thread.sleep(3000);
			clickElement(driver, enableCheckbox,"normal");
		}catch(Exception e) {
			
		}
		
	}
	
	public boolean isRemoteAccessEnabled() {
		WebElement elm = availableElement(driver, enableCheckbox, "none");
		if (elm.isSelected()) {
			return true;
		}
		return false;
	}
	
	
	public void enterUser(String user) {
		availableElement(driver, login, user);
	}
	
	public String getUsername() {
		WebElement elm = availableElement(driver, login, "none");
		return elm.getAttribute("value");
	}
	
	public void enterPassword(String pass) {
		availableElement(driver, password, pass);
	}
	
	public String getPassword() {
		WebElement elm = availableElement(driver, password, "none");
		return elm.getAttribute("value");
	}
	
	public void enterPort(String port) {
		availableElement(driver, this.port, port);
	}
	
	public String getPort() {
		WebElement elm = availableElement(driver, this.port, "none");
		return elm.getAttribute("value");
	}
	
	public void create() {
		try {
			
			clickElement(driver, submit,"normal");
			Thread.sleep(1500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void toFrame(){
		switchToFrame(driver);
	}
}