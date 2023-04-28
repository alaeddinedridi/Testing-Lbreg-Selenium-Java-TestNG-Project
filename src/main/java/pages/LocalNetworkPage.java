package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import base.BasePage;

public class LocalNetworkPage extends BasePage{

	private WebDriver driver;
	private By networkTile = By.id("networkAdvanced");
	private By firewallTile = By.id("networkFirewall");
	private By vpnTile = By.id("internetVPNTitle");
	
	public LocalNetworkPage(WebDriver driver) {
		this.driver=driver;
	}
	
	
	public NetworkPage clickNetworkTile(){
		clickElement(driver,networkTile);
        return new NetworkPage(driver);
    }
	
	public FirewallPage clickFirewallTile(){
		clickElement(driver,firewallTile);
        return new FirewallPage(driver);
    }
	
	public VPNPage clickVPNTile(){
		clickElement(driver,vpnTile);
        return new VPNPage(driver);
    }
}
