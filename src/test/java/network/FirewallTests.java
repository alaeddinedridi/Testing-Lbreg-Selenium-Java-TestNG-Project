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
		
	@Test(priority = 1,dataProvider = "firewallLevel",dataProviderClass = FirewallDataProvider.class)
	public void testSecurityLevel(String firewallData) {
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
		firewallPage= localNetworkPage.clickFirewallTile();
		firewallPage.toFrame();
		firewallPage.chooseSecurityLevel(firewallData);
		firewallPage.saveSecLevel();
		firewallPage.goBack();
		localNetworkPage.clickFirewallTile();
		firewallPage.toFrame();
		firewallPage.accessRulesPage();
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(firewallPage.getPort(), "10544", "Remote access port is different");
//        softAssert.assertAll();
	}
	
	
	@Test(priority = 2,dataProvider = "firewallRules",dataProviderClass = FirewallDataProvider.class,dependsOnMethods = { "testSecurityLevel" })

	public void testAddRules(HashMap<String, String> firewallData) {
		
		System.out.println("from excel : "+firewallData.get("RuleName"));
		
		String ruleName=firewallData.get("RuleName");
		String protocol=firewallData.get("Protocol");
		String srcAddr=firewallData.get("srcAddr");
		String srcMask=firewallData.get("srcMask");
		String srcPort=firewallData.get("srcPort");
		String remoteAddr=firewallData.get("remoteAddr");
		String remoteMask=firewallData.get("remoteMask");
		String remotePort=firewallData.get("remotePort").substring(0, firewallData.get("remotePort").indexOf('.'));
		String action=firewallData.get("Action");
		
		firewallPage.addIPv4Rule(ruleName,protocol,srcAddr,srcMask,srcPort,remoteAddr,remoteMask,remotePort,action);
		
//		firewallPage.goBack();
		//firewallPage.accessRulesPage();
		
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(firewallPage.findRules(2,"test2","test1"), "Firewall rules not found");
//        softAssert.assertAll();
	}
	
}