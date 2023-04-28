package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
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
	private By dyndns_tab = By.id("tab_information_dyndns");
	private By rule_name_select = By.id("natFTP");
	private By rule_name = By.id("natFTP_alt");
	private By npat_int_port = By.id("natPortInt");
	private By npat_ext_port = By.id("natPortExt");
	private By npat_protocol = By.id("protocole");
	private By npat_create_btn = By.id("submit");
	private By devices = By.id("equip");
	private By dns_tab= By.id("tab_information_dns");
	private By upnp_tab = By.id("tab_information_upnp");
	private By dns_row= By.className("conf-table-row");
	private By static_devices_list= By.id("tools");
	private By static_dhcp_btn=By.id("add");
	private By dyndns_type=By.id("type");
	private By dyndns_hostname = By.id("hostName");
	private By dyndns_user = By.id("mail");
	private By dyndns_psw = By.id("password");
	private By dyndns_create = By.id("submit");
	private By loader = By.className("loading_screen");
	private By returnBtn = By.id("app_close");
	private By upnp = By.id("UPnPServ_true");
	private By upnp_confirm = By.id("popup_upnp_confirmation_submit");
	private By time_list = By.id("NTPtime");
	private By ntp_tab = By.id("tab_information_ntp");
	private By dmz_tab = By.id("tab_information_dmz");
	private By dmz_list = By.id("DMZEquip");
	
	public NetworkPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void setTime(String option){
		selectElement(driver, time_list, option);
	}
	
	public void setDMZ(String option){
		try {
			Thread.sleep(3000);
			selectElement(driver, dmz_list, option);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void goBack() {
		clickElement(driver, returnBtn);
	}
	
	public void toFrame(){
		switchToFrame(driver);
	}
	
	public void setUpnp() {
		clickElement(driver, upnp);
	}
	
	public void saveWithoutPopup() {
		clickElement(driver, submit);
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
	
	public void save(String tab) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(60));
		WebElement elm= wait.until(ExpectedConditions.elementToBeClickable(submit));
		if (elm.isEnabled()) {
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", elm);			
		}else {
			System.out.println("elm not enabled");
		}
		
		if (tab == "dhcp") {
			WebElement btn_confirm = wait.until(ExpectedConditions.elementToBeClickable(confirm));
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", btn_confirm);
		}else if (tab == "upnp") {
			WebElement popup_upnp_confirmation = wait.until(ExpectedConditions.elementToBeClickable(upnp_confirm));
			((JavascriptExecutor)driver).executeScript("arguments[0].click();", popup_upnp_confirmation);
		}
		
		
	}
	
	public void addDHCPStatic() {
		try {
			Thread.sleep(5000);
			List<String> static_devices= new ArrayList<String>();
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(60));
			
			List<WebElement> devices = new Select(wait.until(ExpectedConditions.presenceOfElementLocated(static_devices_list))).getOptions();
			System.out.println("devices are : "+devices);
			for (int i=0;i<devices.size()-1;i++) {
//				static_devices.add(devices.get(i).getText());
				selectElement(driver,static_devices_list,devices.get(i).getText());
				clickElement(driver, static_dhcp_btn);
			}
			
			System.out.println(static_devices);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
	
	public void switchTab(String tab_name) {
		try {
			Thread.sleep(5000);
			if (tab_name == "npat") {
				clickElement(driver,npat_tab);
			}else if (tab_name == "dns") {
				clickElement(driver,dns_tab);
			}else if (tab_name == "dyndns") {
				clickElement(driver,dyndns_tab);
			}else if (tab_name == "upnp") {
				clickElement(driver, upnp_tab);
			}else if (tab_name == "ntp") {
				clickElement(driver, ntp_tab);
			}else if (tab_name == "dmz") {
				clickElement(driver, dmz_tab);
			}
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	public void addDNS(String name) {
		try {
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			List<WebElement> dns_list= wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(dns_row));
			List<WebElement> dns_btns=new ArrayList<WebElement>();
			List<String> ids = new ArrayList<String>();
			
			
			
			
			
			for (int i=1;i<dns_list.size();i++) {
				ids.add(dns_list.get(i).getAttribute("id"));
			}
			
			
			//remove empty elements
			ids.removeAll(Arrays.asList(""));
			
			for (String id : ids) {
				
				By dns_name_field = By.id(id+"_dns_value");
				By dns_entry = By.id(id);
				
				System.out.println("DNS Name field : "+ dns_name_field);
				System.out.println("DNS entry" + dns_entry);
				//example of xpath
				//By.xpath("//table[@id='id']//tr[last()]//td[last()]");
				
				System.out.println("Check if there's a dns name filled");
				if (availableElement(driver,dns_name_field,"none").getAttribute("value").length()>0) {
//					System.out.println("the value is :" + availableElement(driver,dns_name_field,id).getAttribute("value"));
					System.out.println("YES there is a dns");
					clickElement(driver, dns_name_field);
					continue;
				}
				System.out.println("No DNS name filled");
				System.out.println("Trying to set DNS");
				availableElement(driver, dns_name_field, id);
				WebElement save_dns = availableElement(driver, dns_entry, "none").findElement(By.xpath("//td[last()]//span[contains(@class, 'save')]"));
				HashMap<String, WebElement> hash_map = new HashMap<String, WebElement>();
				for (int i=1;i<dns_list.size();i++) {
					hash_map.put(dns_list.get(i).getAttribute("id"), save_dns);
				}
				for (Entry<String, WebElement> set :
					hash_map.entrySet()) {
		 
		            // Printing all elements of a Map
		            System.out.println(set.getKey() + " = "
		                               + set.getValue());
		        }
				
				System.out.println("this is the save button : "+hash_map.get(id));
				clickElement(driver, dns_name_field);
				new Actions(driver)
                .click(hash_map.get(id))
                .perform();
//				hash_map.get(id).click();
//				save_dns.click();
				System.out.println("DNS set, ohohohoho");
				//selenium cannot find elements with display none so we use javascript
				
//				WebDriverWait waitDriver = new WebDriverWait(driver,Duration.ofSeconds(20));
//
//				waitDriver.until(new ExpectedCondition<Boolean>() {
//				    public Boolean apply(WebDriver driver) {
//				    	WebElement loader_elm=availableElement(driver, loader, "none");
//				    	JavascriptExecutor je = (JavascriptExecutor)driver;
//				    	Object style=je.executeScript("return arguments[0].getAttribute('style');", loader_elm);
//				    	System.out.println("style value of the element is "+style);
//				        if(style.equals("display: none;"))
//				            return true;
//				        else
//				            return false;
//				    }
//				});
				
				System.out.println("enregistrer for "+dns_entry+" :"+save_dns);
				
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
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
	
	public void createDyndns(String domain_name,String user, String password) {
		selectElement(driver,dyndns_type,"dyndns");
		availableElement(driver,dyndns_hostname,domain_name);
		availableElement(driver,dyndns_user,user);
		availableElement(driver,dyndns_psw,password);
		clickElement(driver,dyndns_create);
	}
	
}
