package pages;

import java.time.Duration;
import java.util.List;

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
	private By npat_tab= By.id("tab_information_natpat");
	private By rule_name_select = By.id("natFTP");
	private By rule_name = By.id("natFTP_alt");
	private By npat_int_port = By.id("natPortInt");
	private By npat_ext_port = By.id("natPortExt");
	private By npat_protocol = By.id("protocole");
	private By npat_create_btn = By.id("submit");
	private By devices = By.id("equip");
	private By dns_tab= By.id("tab_information_dns");
	private By dns_name= By.className("conf-table-row");
	
//	private By loader = By.className("loading_screen_spinner");
	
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
		if (elm.isEnabled()) {
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", elm);			
		}else {
			System.out.println("elm not enabled");
		}
		WebElement btn_confirm = wait.until(ExpectedConditions.elementToBeClickable(confirm));
		((JavascriptExecutor)driver).executeScript("arguments[0].click();", btn_confirm);
	}
	
	
	public void switchToNatPat() {
		try {
			Thread.sleep(4000);
			clickElement(driver,npat_tab);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	public void switchToDNS() {
		try {
			Thread.sleep(4000);
			clickElement(driver,dns_tab);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void addDNS(String name) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		List<WebElement> dns_list= wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(dns_name));
		List<WebElement> dns_rows=null;
		System.out.println("before loop row");
		for (WebElement row : dns_list) {
			System.out.println("for each row : "+ row);
			dns_rows.add(row.findElement(By.id(row.getAttribute("id")+"_dns_value")));
			System.out.println("added row");
		}
		System.out.println(dns_rows);
	}
	
	public void createRule(String name_option,String name, String int_port, String ext_port, String Protocol_option,String devices_option) {
		try {
			Thread.sleep(4000);
			selectElement(driver,rule_name_select,name_option);
			availableElement(driver,rule_name,name);
			availableElement(driver,npat_ext_port,ext_port);
			availableElement(driver,npat_int_port,int_port);
			selectElement(driver,npat_protocol,Protocol_option);
			selectElement(driver,devices,devices_option);
			clickElement(driver,npat_create_btn);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
		
	}
	
}
