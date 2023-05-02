package network;

import org.testng.annotations.Test;

import base.BaseTests;
import pages.FirewallPage;
import pages.LocalNetworkPage;
import pages.NetworkPage;

public class FirewallTests extends BaseTests {

	FirewallPage firewallPage;
		
	@Test(priority = 1)
	public void testSecurityLevel() {
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
		firewallPage= localNetworkPage.clickFirewallTile();
		firewallPage.toFrame();
		firewallPage.chooseSecurityLevel("custom");
		firewallPage.saveSecLevel();
		firewallPage.goBack();
		localNetworkPage.clickFirewallTile();
		firewallPage.toFrame();
	}
	
	
	@Test(priority = 2,dependsOnMethods = { "testSecurityLevel" })
	public void testAddRules() {
		
		firewallPage.accessRulesPage();
		firewallPage.addIPv4Rule("test1","TCP","192.168.1.15","255.255.255.0","1-65500","172.16.33.10","255.255.255.0","6709","Accept");
		firewallPage.addIPv4Rule("test2","TCP","172.16.33.10","255.255.255.0","1-65500","192.168.1.15","255.255.255.0","6710","Drop");
	}
	
}
