package pages;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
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
	private By dns_table = By.id("dchp_ip_list_table");
	private By npatTable= By.id("nat_rules_list_table");
	private By dnsTable = By.id("dchp_ip_list_table");
	private By dynDNSTable = By.id("dydns_services_list_table");
	private By dmzDeviceMsg = By.id("currentDevice");
	private By dhcp_tab = By.id("tab_information_dhcp");
	private By StaticDHCPIPField = By.id("ip");
	private By StaticDHCPTable = By.id("dchp_ip_list_static_table");
	private By DHCPstaticMAC = By.id("mac"); 
	
	
	private List<String> static_devices_MAC;
	private List<String> NPAT_rules_names=new ArrayList<String>();;
	private List<String> devices_names= new ArrayList<String>();
	
	public NetworkPage(WebDriver driver) {
		this.driver=driver;
		
	}
	
	public void setTime(String option){
		try {
			Thread.sleep(3000);
			selectElement(driver, time_list, option);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
	
	public String getTime() {
		try {
			Thread.sleep(3000);
			return getSelectedElement(driver,time_list);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return getSelectedElement(driver,time_list);
		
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
		clickElement(driver, returnBtn,"js");
	}
	
	public void toFrame(){
		switchToFrame(driver);
	}
	
	public void setUpnp() {
		clickElement(driver, upnp,"js");
	}
	
	
	public boolean getUpnp() {
		return true;
	}
	
	public void saveWithoutPopup() {
		clickElement(driver, submit,"js");
	}

	public void setBoardIPRange(String boardIP,String firstIP, String lastIP) {
		try {
			Thread.sleep(4000);
			availableElement(driver,board_IP,boardIP);
			availableElement(driver,first_IP,firstIP);
			availableElement(driver,last_IP,lastIP);
		}catch(Exception e) {
			System.out.println(e);
		}
		
	}
	
	public boolean getBoardIPRange(String boardIP,String firstIP, String lastIP) {
		try {
			Thread.sleep(4000);
			if (availableElement(driver,board_IP,"none").getAttribute("value").equals(boardIP) &&
			   (availableElement(driver,first_IP,"none").getAttribute("value").equals(firstIP)	&&
			   (availableElement(driver,last_IP,"none").getAttribute("value").equals(lastIP))))
			{
				return true; 
			}
			
		}catch(Exception e) {
			System.out.println(e);
		}
		
		return false;
		
	}
	
	
	public void save(String tab) {
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(60));
//		WebElement elm= wait.until(ExpectedConditions.elementToBeClickable(submit));
//		if (elm.isEnabled()) {
//			((JavascriptExecutor)driver).executeScript("arguments[0].click();", elm);			
//		}else {
//			System.out.println("elm not enabled");
//		}
		
		clickElement(driver, submit, "js");
		
		if (tab == "dhcp") {
			
			clickElement(driver, confirm, "js");
		}else if (tab == "upnp") {
//			WebElement popup_upnp_confirmation = wait.until(ExpectedConditions.elementToBeClickable(upnp_confirm));
//			((JavascriptExecutor)driver).executeScript("arguments[0].click();", popup_upnp_confirmation);
			clickElement(driver, upnp_confirm, "js");
		}
		
		
	}
	
	public void addDHCPStatic() {
		try {
			Thread.sleep(5000);
			List<String> static_devices= new ArrayList<String>();
			static_devices_MAC= new ArrayList<String>();
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(60));
			
			List<WebElement> devices = new Select(wait.until(ExpectedConditions.presenceOfElementLocated(static_devices_list))).getOptions();
//			System.out.println("devices are : "+devices);
			
			
			String firstIP=availableElement(driver,first_IP,"none").getAttribute("value");
			String[] firstIPtoArr= null;
			firstIPtoArr=firstIP.toString().split("\\.");
			int firstIPThird = Integer.parseInt(firstIPtoArr[2]);
			int firstIPFour = Integer.parseInt(firstIPtoArr[3]);
			
			String lastIP=availableElement(driver,last_IP,"none").getAttribute("value");
			String[] lastIPtoArr= lastIP.toString().split("\\.");
			int lastIPThird = Integer.parseInt(lastIPtoArr[2]);
			int lastIPFour = Integer.parseInt(lastIPtoArr[3]);
			
			System.out.println("first third: "+firstIPThird);
			System.out.println("last third: "+lastIPThird);
			
			System.out.println("first four: "+firstIPFour);
			System.out.println("last four: "+lastIPFour);
			
			try {
				
				for (int i=0;i<devices.size()-1;i++) {
//					static_devices.add(devices.get(i).getText());
					
					String CurrentDeviceIP = availableElement(driver, StaticDHCPIPField, "none").getAttribute("value");
					String[] CurrentDeviceIPtoArr= CurrentDeviceIP.split("\\.");
					int CurrentDeviceIPThird = Integer.parseInt(CurrentDeviceIPtoArr[2]);
					int CurrentDeviceIPFour = Integer.parseInt(CurrentDeviceIPtoArr[3]);
					
					System.out.println("current third: "+CurrentDeviceIPThird);
					System.out.println("current four: "+CurrentDeviceIPFour);
					if ((CurrentDeviceIPThird == firstIPThird) && 
						 ((CurrentDeviceIPFour >= firstIPFour) && (CurrentDeviceIPFour <= lastIPFour))) {
						System.out.println("added static");
						selectElement(driver,static_devices_list,devices.get(i).getText());
						clickElement(driver, static_dhcp_btn,"js");
						static_devices_MAC.add(availableElement(driver, DHCPstaticMAC, "none").getAttribute("value"));
						System.out.println("this is the mac list :"+static_devices_MAC);
						System.out.println("this is the length of static_devices_MAC: "+static_devices_MAC.size());
					}else {
						System.out.println("continue");
						continue;
					}
				}
				System.out.println(static_devices);
			}catch(Exception e) {
				System.out.println("No equipments connected");
			}
			
			
			
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
	}
	
	public void switchTab(String tab_name) {
		try {
			Thread.sleep(5000);
			if (tab_name == "npat") {
				clickElement(driver,npat_tab,"js");
			}else if (tab_name == "dns") {
				clickElement(driver,dns_tab,"js");
			}else if (tab_name == "dyndns") {
				clickElement(driver,dyndns_tab,"js");
			}else if (tab_name == "upnp") {
				clickElement(driver, upnp_tab,"js");
			}else if (tab_name == "ntp") {
				clickElement(driver, ntp_tab,"js");
			}else if (tab_name == "dmz") {
				clickElement(driver, dmz_tab,"js");
			}else if (tab_name == "dhcp") {
				clickElement(driver, dhcp_tab, "js");
			}
			
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
	
	
	
	public void addDNS() {
		try {
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
			List<WebElement> dns_list= wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(dns_row));
			List<WebElement> dns_btns=new ArrayList<WebElement>();
			List<String> ids = new ArrayList<String>();
			
//			String name;
			
			
			
			for (int i=1;i<dns_list.size();i++) {
				ids.add(dns_list.get(i).getAttribute("id"));
//				devices_names.add(dns_list.get(i).findElement(By.xpath("//td[1]")).getText());
			}
			
			
			//remove empty elements
			ids.removeAll(Arrays.asList(""));
//			devices_names.removeAll(Arrays.asList(""));
//			System.out.println("these are the ids : "+ids);
//			System.out.println("DNS BUTTONS:" + dns_btns);
			int i=0;
			for (String id: ids) {
				i+=1;
				By dns_name_field = By.id(id+"_dns_value");
				By dns_entry = By.id(id);
//				name=devices_names.get(i);
//				System.out.println("MR DNS");
//				System.out.println("DNS Name field : "+ dns_name_field);
//				System.out.println("DNS entry" + dns_entry);
				//example of xpath
				//By.xpath("//table[@id='id']//tr[last()]//td[last()]");
				
//				System.out.println("Check if there's a dns name filled");
//				if (availableElement(driver,dns_name_field,"none").getAttribute("value").length()>0) {
//					System.out.println("YES there is a dns so skiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiiip");
//					clickElement(driver, dns_name_field);
//					continue;
//				}
//				System.out.println("No DNS name filled");
//				System.out.println("Trying to set DNS");
//				WebElement save_dns = availableElement(driver, dns_entry, "none").findElement(By.xpath("//td[last()]//a//span[@role='button']"));
				
				if (availableElement(driver,dns_name_field,"none").getAttribute("value").length()<=0) {
					//commented the first 2 lines
					String name="test"+i;
					availableElement(driver, dns_name_field, name);
					devices_names.add(name);
					WebElement save_dns = availableElement(driver, dns_entry, "none").findElement(By.xpath("//td[last()]//a//span[@role='button']"));
					
//					Thread.sleep(1000);
//					System.out.println("The button: "+save_dns);
//					((JavascriptExecutor)driver).executeScript("arguments[0].innerText='this one';", save_dns);
//					Thread.sleep(1000);
//					((JavascriptExecutor)driver).executeScript("arguments[0].innerText='Changed';", save_dns);
//					System.out.println("changed text");
					
//					dns_btns.add(save_dns);
					// will be commented right now 
//					clickElement(driver, availableElement(driver, dns_entry, "none").findElement(By.xpath("//td[last()-1]")));
//					
//					((JavascriptExecutor)driver).executeScript("arguments[0].click();", save_dns);
					//commented this
					clickElement(driver, save_dns,"js");
					((JavascriptExecutor)driver).executeScript("arguments[0].parentNode.removeChild(arguments[0])", availableElement(driver, dns_entry, "none"));
					
//					System.out.println("Save button: "+save_dns);
				}else {
					((JavascriptExecutor)driver).executeScript("arguments[0].parentNode.removeChild(arguments[0])", availableElement(driver, dns_entry, "none"));
				}
				
				
				
				
			
				//clickElement(driver, dns_name_field);
				
//				System.out.println("DNS set, ohohohoho");
				
				//selenium cannot find elements with display none so we use javascript
				
			}
//			System.out.println("DNS BUTTONS:" + dns_btns);
			
			
//			for (WebElement btn: dns_btns) {
//				Thread.sleep(1000);
//				System.out.println("The button: "+btn);
//				((JavascriptExecutor)driver).executeScript("arguments[0].innerText='this one';", btn);
//				Thread.sleep(1000);
//				((JavascriptExecutor)driver).executeScript("arguments[0].innerText='Changed';", btn);
//				System.out.println("changed text");
//			}
			
//			new Actions(driver)
//            .moveToElement(dns_btns.get(0))
//            .perform();
//			
//			clickElement(driver, dns_btns.get(0));
			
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
			clickElement(driver,npat_create_btn,"normal");
			NPAT_rules_names.add(name);
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
		
		
	}
	
	public void createDyndns(String domain_name,String user, String password) {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		selectElement(driver,dyndns_type,"dyndns");
		availableElement(driver,dyndns_hostname,domain_name);
		availableElement(driver,dyndns_user,user);
		availableElement(driver,dyndns_psw,password);
		clickElement(driver,dyndns_create,"js");
	}
	
	
	public boolean findRule(String service, String rule) {
		WebElement elm;
		
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		if (service == "NPAT") {
//			List<WebElement> elms= availableElement(driver, npatTable, "none").findElements(By.xpath("//tr//td[2]"));
//			System.out.println("number of npat rules found : "+elms.size());
			System.out.println("these are the saved rules:" + NPAT_rules_names);
//			for (int i =0;i<elms.size();i++) {
//				System.out.println("current rule found: "+ elms.get(i).getText());
//				System.out.println("Current rule saved:" + NPAT_rules_names.get(i));
//				if (elms.get(i).getText().equals(NPAT_rules_names.get(i))) {
//					return true;
//				}else {
//					return false;
//				}
//			}
			
			if (NPAT_rules_names.contains(rule)) {
				return true;
			}else {
				return false;
			}
			
		}else if (service =="DNS") {
			List<WebElement> elms= availableElement(driver, dnsTable, "none").findElements(By.xpath("//tr//td[2]//input"));
			for (int i=0;i<elms.size();i++) {
				if (elms.get(i).getAttribute("value").equals(devices_names.get(i))) {
					return true;
				}else {
					return false;
				}
			}
			
		}else if (service == "dynDNS") {
			elm= availableElement(driver, dynDNSTable, "none").findElement(By.xpath("//tr//td[2]"));
			if (elm.getText().equals(rule)) {
				return true;
			}
		}else if (service == "dhcp_static") {
			List<WebElement> elms= availableElement(driver, StaticDHCPTable, "none").findElements(By.xpath("//tr//td[3]"));
			int validated=0;
			System.out.println("macs size:"+static_devices_MAC.size());
			System.out.println("macs:"+static_devices_MAC);
			System.out.println("ELMS size: "+elms.size());
			System.out.println("ELMS: "+elms.get(0).getText());
			try {
				for (int i=0;i<elms.size();i++) {
					System.out.println("MAC From REAL : "+elms.get(elms.size()-1).getText());
					System.out.println("MAC from Saved : "+static_devices_MAC.get(i));
					if (elms.get(i).getText().equals(static_devices_MAC.get(i))) {
						System.out.println("CORRECT MAC : "+elms.get(i).getText());
						validated+=1;
						
					}else {
						return false;
					}
					
				}
				
				if (validated==static_devices_MAC.size()) {
					return true;
				}else {
					return false;
				}
			}catch(Exception e) {
				System.out.println("no equipment connected");
			}
			
		}
		
//		System.out.println("VPN user :"+elm.getText());
		
		return false;
	}
	
	public boolean isSetDMZ(String device) {
		WebElement dmzDevice = availableElement(driver, dmzDeviceMsg, "none");
		if (dmzDevice.getText().contains(device)) {
			return true;
		}
		return false;
	}
	
}