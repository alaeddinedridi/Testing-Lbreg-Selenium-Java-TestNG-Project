package pages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import base.BasePage;

public class FirewallPage extends BasePage{
	private WebDriver driver;
	By customRadioBtn = By.id("security_Custom");
	By saveLevelBtn = By.xpath("//input[@id='submit']");
	By customRulesLink = By.id("customLink");
	By returnBtn = By.id("app_close");
	By addRuleLink = By.id("addRules_ipv4");
	
	By ruleName = By.id("application");
	By protocol = By.id("prococole");
	By IPSource = By.id("IPsource");
	By sourceMask = By.id("maskSource");
	By sourcePort = By.id("portSource");
	By IPDest = By.id("IPdest");
	By destMask = By.id("maskDest");
	By destPort = By.id("portDest");
	By action = By.id("action");
	By saveRuleBtn = By.id("popup_confirm_submit");
	By ip4Table = By.id("firewall_list_ipv4_table");
	
	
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
		clickElement(driver, saveLevelBtn,"js");
		clickElement(driver, returnBtn,"js");
//		new Actions(driver).moveToElement(availableElement(driver,saveLevelBtn,"none")).click().build().perform();
	}
	
	public void accessRulesPage() {
		try {
			Thread.sleep(3000);
			clickElement(driver, customRulesLink,"normal");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
			
//		try {
//			Thread.sleep(3000);
//			WebElement elm = availableElement(driver,customRulesLink,"none");
//			new Actions(driver).moveToElement(elm).click().build().perform();
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		
//		((JavascriptExecutor)driver).executeScript("arguments[0].click();", clickElement(driver, customRulesLink));
		
	}
	
	public void addIPv4Rule(String name,String protocol,String IPSource, String sMask, String sPort, String IPDest, String dMask, String dPort,String action) {
		try {
			Thread.sleep(3000);
			clickElement(driver, addRuleLink,"js");
			availableElement(driver, ruleName, name);
			selectElement(driver, this.protocol, protocol);
			availableElement(driver, this.IPSource, IPSource);
			availableElement(driver, sourceMask, sMask);
			availableElement(driver, sourcePort, sPort);
			availableElement(driver, this.IPDest, IPDest);
			availableElement(driver, destMask, dMask);
			availableElement(driver, destPort, dPort);
			selectElement(driver, this.action, action);
			clickElement(driver, saveRuleBtn,"js");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		
	}
	
	public boolean findRules(int rules,String rule2,String rule1) {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<WebElement> elms= availableElement(driver, ip4Table, "none").findElements(By.xpath("//tr//td[1]"));
		List<String> elmsNames = new ArrayList<String>();
		int nbrRulesFound=0;
		for (int i = elms.size()-1; i>=(elms.size()-1)-rules; i--) {
			elmsNames.add(elms.get(i).getText());
			elmsNames.removeAll(Arrays.asList(""));
			System.out.println(elmsNames);
		}
		
		for (int i =0;i<=elmsNames.size()-1;i++) {
			System.out.println("Name of rule " + i + " :"+ elmsNames.get(i));	
			System.out.println("before comparing");
			
			if (elmsNames.get(i).equals(rule1) | elmsNames.get(i).equals(rule2)) {
				System.out.println("inside comparison");
				nbrRulesFound+=1;
			}
		}
		
		System.out.println("before last :"+nbrRulesFound);
		if (nbrRulesFound == rules) {
			System.out.println("inside last");
			return true;
		}
		
		return false;
	}
	
	public void goBack() {
		System.out.println("clicked on goBack");
		clickElement(driver, returnBtn,"js");
	}
}