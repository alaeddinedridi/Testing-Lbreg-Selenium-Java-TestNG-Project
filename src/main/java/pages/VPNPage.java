package pages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import base.BasePage;

public class VPNPage extends BasePage{
	
	private WebDriver driver;
	private By vpnTile = By.id("internetVPNTitle");
	private By vpnSite = By.id("tab_vpnSite2site");
	private By vpnNomade = By.id("tab_vpnNomade");
	private By add = By.xpath("//div[contains(@id,'content_template_container')]//a[contains(text(), 'Ajouter') or contains(text(), 'Add')]");
	private By username = By.id("user_name");
	private By password = By.id("password");
	private By confirmPassword = By.id("password_confirm");
	private By save = By.id("changepwd_save");
	private By enableNomade = By.xpath("//div[contains(@class,'conf-table-ractive-checkbox')]//div[contains(@class,'conf-table-ractive-checkbox-image')]");
	private By siteName = By.id("site_name");
	private By remoteIP = By.id("ip");
	private By remoteNetworkIP = By.id("distant_ip");
	private By generateSharedKeyBtn = By.id("generate_ipSec_key_site");
	private By remoteEquipmentList = By.xpath("//div[contains(@id,'distantEquipSelect')]//select[contains(@class,'select')]");
	private By siteSave = By.id("site_save");
	private By usersTable = By.xpath("//table");
	
	public VPNPage(WebDriver driver) {
		this.driver=driver;	
	}
	
	public void addSite() {
		clickElement(driver, siteSave,"normal");
	}
	
	public void enterSiteName(String name) {
		availableElement(driver, siteName,name);
	}
	
	public void selectRemoteEquipment(String option) {
		selectElement(driver, remoteEquipmentList, option);
	}
	
	public void enterRemoteAddress(String address) {
		availableElement(driver, remoteIP,address);
	}
	
	public void enterRemoteNetworkIP(String address) {
		availableElement(driver, remoteNetworkIP,address);
	}
	
	public void generateSharedKey() {
		clickElement(driver, generateSharedKeyBtn,"normal");
	}
	
	public void EnableNomadeStatus() {
		try {
			Thread.sleep(4000);
//			((JavascriptExecutor)driver).executeScript("arguments[0].click();", enableNomade);
			clickElement(driver, enableNomade,"js");
		}catch(Exception e) {
			System.out.println(e);
		}
	}
	
	public void addUser() {
		try {
			Thread.sleep(3000);
			clickElement(driver, add,"normal");
		}catch(Exception e) {
			System.out.println(e);
		}
		
	}
	
	public void createNomade() {
		try {
			Thread.sleep(1000);
			clickElement(driver, save,"normal");
		}catch(Exception e) {
			
		}
		
	}
	
	public void enterUsername(String text) {
		availableElement(driver, username, text);
	}
	
	public void enterPassword(String psw) {
		availableElement(driver, password, psw);
	}
	
	public void enterConfirmPassword(String psw) {
		availableElement(driver, confirmPassword,psw);
	}
	
	
	public void switchTab(String tab_name) {
		try {
			Thread.sleep(3000);
			if (tab_name == "site") {
				clickElement(driver,vpnSite,"js");
			}else if (tab_name == "nomade") {
				clickElement(driver,vpnNomade,"js");
			}
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	public boolean findUser(String vpnName) {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		WebElement elm= availableElement(driver, usersTable, "none").findElement(By.xpath("//tr//td[2]//span"));
		System.out.println("VPN user :"+elm.getText());
		if (elm.getText().equals(vpnName)) {
			return true;
		}

		
		return false;
	}
	
}
