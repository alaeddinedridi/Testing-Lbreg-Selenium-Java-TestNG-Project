package network;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.FirewallDataProvider;
import dataproviders.RemoteAccessDataProvider;
import pages.FirewallPage;
import pages.LocalNetworkPage;
import pages.NetworkPage;


// I have to review these tests


public class FirewallTests extends BaseTests {

	FirewallPage firewallPage;
		
	@Test(priority = 1,dataProvider = "firewall",dataProviderClass = FirewallDataProvider.class)
	public void testSecurityLevel(HashMap<String, String> firewallData) {
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
		firewallPage= localNetworkPage.clickFirewallTile();
		firewallPage.toFrame();
		firewallPage.chooseSecurityLevel(firewallData.get("Level"));
		firewallPage.saveSecLevel();
		firewallPage.goBack();
		localNetworkPage.clickFirewallTile();
		firewallPage.toFrame();
		
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(firewallPage.getPort(), "10544", "Remote access port is different");
//        softAssert.assertAll();
	}
	
	
	@Test(priority = 2,dataProvider = "firewall",dataProviderClass = FirewallDataProvider.class,dependsOnMethods = { "testSecurityLevel" })

	public void testAddRules(HashMap<String, String> firewallData) {
		
		System.out.println("from excel : "+firewallData.get("RuleName"));
		
		
		firewallPage.accessRulesPage();
		
		firewallPage.addIPv4Rule(firewallData.get("RuleName"),firewallData.get("Protocol"),firewallData.get("srcAddr"),firewallData.get("srcMask"),firewallData.get("srcPort"),firewallData.get("remoteAddr"),firewallData.get("remoteMask"),firewallData.get("remotePort"),firewallData.get("Action"));
		
		firewallPage.goBack();
		//firewallPage.accessRulesPage();
		
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(firewallPage.findRules(2,"test2","test1"), "Firewall rules not found");
//        softAssert.assertAll();
	}
	
}