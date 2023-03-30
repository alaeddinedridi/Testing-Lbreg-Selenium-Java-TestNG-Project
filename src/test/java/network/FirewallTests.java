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
	}
	
	
	@Test(priority = 2,dependsOnMethods = { "testSecurityLevel" })
	public void testAddRules() {
		firewallPage.accessRulesPage();
	}
	
}
