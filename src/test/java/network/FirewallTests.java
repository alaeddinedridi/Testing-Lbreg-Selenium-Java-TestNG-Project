package network;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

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
		firewallPage.chooseSecurityLevel(FW_SECURITY_LEVEL);
		firewallPage.saveSecLevel();
		firewallPage.goBack();
		localNetworkPage.clickFirewallTile();
		firewallPage.toFrame();
		
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(firewallPage.getPort(), "10544", "Remote access port is different");
//        softAssert.assertAll();
	}
	
	
	@Test(priority = 2,dependsOnMethods = { "testSecurityLevel" })

	public void testAddRules() {
		
		firewallPage.accessRulesPage();
		
		firewallPage.addIPv4Rule(FW_RULE_NAME,FW_PROTOCOL,FW_SRC_ADDR,FW_SRC_MASK,FW_SRC_PORT,FW_REMOTE_ADDR,FW_REMOTE_MASK,FW_REMOTE_PORT,FW_ACTION);
		firewallPage.addIPv4Rule(FW_RULE_NAME_2,FW_PROTOCOL_2,FW_SRC_ADDR_2,FW_SRC_MASK_2,FW_SRC_PORT_2,FW_REMOTE_ADDR_2,FW_REMOTE_MASK_2,FW_REMOTE_PORT_2,FW_ACTION_2);
		
		firewallPage.goBack();
		//firewallPage.accessRulesPage();
		
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(firewallPage.findRules(2,"test2","test1"), "Firewall rules not found");
//        softAssert.assertAll();
	}
	
}