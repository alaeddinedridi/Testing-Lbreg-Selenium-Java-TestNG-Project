package network;

import static org.testng.Assert.assertTrue;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.NetworkDataProvider;
import pages.FavoritesPage;
import pages.LocalNetworkPage;
import pages.NetworkPage;

public class NetworkTests extends BaseTests {

	//works
//	@Test(priority = 1)
//	public void testStaticDHCP() {
//		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//        networkPage= localNetworkPage.clickNetworkTile();
//        networkPage.toFrame();
//        networkPage.addDHCPStatic();
//        
//        networkPage.switchTab("dns");
//        networkPage.switchTab("dhcp");
//        
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.findRule("dhcp_static","none"), "Static device not found");
//        softAssert.assertAll();
//	}
	
	// this is adding only one rule then throw error
//	@Test(priority = 1,dataProvider = "NPATProvider",dataProviderClass = NetworkDataProvider.class)
//	public void testNATPATConfig(HashMap<String, String> NPATData) {
//		
//		String ruleName=NPATData.get("RuleName");
//		String ruleSRCPort=NPATData.get("SrcPort").substring(0, NPATData.get("SrcPort").indexOf('.'));
//		String ruleDSTPort=NPATData.get("DstPort").substring(0, NPATData.get("DstPort").indexOf('.'));
//		String ruleProtocol=NPATData.get("Protocol");
//		String ruleDevice=NPATData.get("Device").replace(',', '.');
//		
//		  LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//		  networkPage= localNetworkPage.clickNetworkTile();
//		  networkPage.toFrame();
//		    
//		  networkPage.switchTab("npat");
//		  networkPage.createRule("^new^", ruleName, ruleSRCPort, ruleDSTPort,ruleProtocol,ruleDevice);
//		  networkPage.switchTab("dns");
//		  networkPage.switchTab("npat");
//		    
//		  SoftAssert softAssert = new SoftAssert();
//		  softAssert.assertTrue(networkPage.findRule("NPAT",ruleName), "NAT/PAT rule 1 not found");
//		  softAssert.assertAll();
//	}
	
	//works
//	@Test(priority = 6,dataProvider = "DMZProvider",dataProviderClass = NetworkDataProvider.class)
//	public void testDMZ(String device) {
//		  LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//		  networkPage= localNetworkPage.clickNetworkTile();
//		  networkPage.toFrame();
//		networkPage.switchTab("dmz");
//		networkPage.setDMZ(device);
//		networkPage.saveWithoutPopup();
//		
//		networkPage.switchTab("dyndns");
//		networkPage.switchTab("dmz");
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.isSetDMZ(device), "DMZ device not found");
//        softAssert.assertAll();
//	}
//	
//  works
//	@Test(priority = 5,dataProvider = "dynDNS",dataProviderClass = NetworkDataProvider.class)
//	public void testDynDNSConfig(HashMap<String, String> dyndnsData) {
//		String domain=dyndnsData.get("Domain");
//		String username=dyndnsData.get("Username");
//		String password=dyndnsData.get("Password");
//		
//		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//		networkPage= localNetworkPage.clickNetworkTile();
//		networkPage.toFrame();
//		
//        networkPage.switchTab("dyndns");
//        networkPage.createDyndns(domain,username,password);
//        networkPage.switchTab("dns");
//        networkPage.switchTab("dyndns");
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.findRule("dynDNS",domain), "DynDNS not found");
//        softAssert.assertAll();
//	}
//	
//	works
//	@Test(priority = 4)
//	public void testUpnp() {
//		
//		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//		networkPage= localNetworkPage.clickNetworkTile();
//		networkPage.toFrame();
//		
//		networkPage.switchTab("upnp");
//		networkPage.setUpnp();
//		networkPage.save("upnp");
//		
//		SoftAssert softAssert = new SoftAssert();
//		softAssert.assertEquals(networkPage.getUpnp(),true, "Verify that upnp was unchecked");
//		softAssert.assertAll();
//		
//	}
//	works
//	@Test(priority = 3,dataProvider = "NTPProvider",dataProviderClass = NetworkDataProvider.class)
//	public void testNTP(String country) {
//		country = country.substring(0, country.indexOf('.'));
//		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//		networkPage= localNetworkPage.clickNetworkTile();
//		networkPage.toFrame();
//		System.out.println("this is country:"+country);
//		networkPage.switchTab("ntp");
//		networkPage.setTime(country);
//		networkPage.saveWithoutPopup();
//		
//		networkPage.switchTab("upnp");
//		networkPage.switchTab("ntp");
//		
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(networkPage.getTime(),country, "Selected time is different");
//        softAssert.assertAll();
//		
//	}
//	works
//	@Test(priority = 2)
//	public void testDNSConfig() {
//		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//        networkPage= localNetworkPage.clickNetworkTile();
//        networkPage.toFrame();
//        networkPage.switchTab("dns");
//        networkPage.addDNS();  
//        networkPage.switchTab("npat");
//        networkPage.switchTab("dns");
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.findRule("DNS","aladns"), "DNS name was not set");
//        softAssert.assertAll();
//	}
//	
}