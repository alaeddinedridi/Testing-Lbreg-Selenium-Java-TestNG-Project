package network;

import static org.testng.Assert.assertTrue;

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
	
	//works
//	@Test(priority = 1,dataProvider = "NPATProvider",dataProviderClass = NetworkDataProvider.class)
//	public void testNATPATConfig() {

//        networkPage.switchTab("npat");
//        networkPage.createRule("^new^", NPAT_RULE_NAME, NPAT_RULE_SOURCE_PORT, NPAT_RULE_DESTINATION_PORT,NPAT_RULE_PROTOCOL,NPAT_RULE_DEVICE);
//        networkPage.createRule("^new^", NPAT_RULE_NAME_2, NPAT_RULE_SOURCE_PORT_2, NPAT_RULE_DESTINATION_PORT_2,NPAT_RULE_PROTOCOL_2,NPAT_RULE_DEVICE);
//        networkPage.createRule("^new^", NPAT_RULE_NAME_3, NPAT_RULE_SOURCE_PORT_3, NPAT_RULE_DESTINATION_PORT_3,NPAT_RULE_PROTOCOL_3,NPAT_RULE_DEVICE);
//        networkPage.switchTab("dns");
//        networkPage.switchTab("npat");
//        
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.findRule("NPAT",NPAT_RULE_NAME), "NAT/PAT rule 1 not found");
//        softAssert.assertTrue(networkPage.findRule("NPAT",NPAT_RULE_NAME_2), "NAT/PAT rule 2 not found");
//        softAssert.assertTrue(networkPage.findRule("NPAT",NPAT_RULE_NAME_3), "NAT/PAT rule 3 not found");
//        softAssert.assertAll();
//	}
	
	//works
//	@Test(priority = 6,dataProvider = "DMZProvider",dataProviderClass = NetworkDataProvider.class)
//	public void testDMZ() {
//		networkPage.switchTab("dmz");
//		networkPage.setDMZ(DMZ_DEVICE);
//		networkPage.saveWithoutPopup();
//		
//		networkPage.switchTab("dyndns");
//		networkPage.switchTab("dmz");
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.isSetDMZ(DMZ_DEVICE), "DMZ device not found");
//        softAssert.assertAll();
//	}
//	
//  works
//	@Test(priority = 5,dataProvider = "dynDNS",dataProviderClass = NetworkDataProvider.class)
//	public void testDynDNSConfig() {
//        networkPage.switchTab("dyndns");
//        networkPage.createDyndns(DYN_DOMAIN,DYN_USERNAME,DYN_PASSWORD);
//        networkPage.switchTab("dns");
//        networkPage.switchTab("dyndns");
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.findRule("dynDNS",DYN_DOMAIN), "DynDNS not found");
//        softAssert.assertAll();
//	}
//	
//	works
//	@Test(priority = 4)
//	public void testUpnp() {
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
//	public void testNTP() {
//		
//		networkPage.switchTab("ntp");
//		networkPage.setTime(NTP_COUNTRY);
//		networkPage.saveWithoutPopup();
//		
//		networkPage.switchTab("upnp");
//		networkPage.switchTab("ntp");
//		
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(networkPage.getTime(),NTP_COUNTRY, "Selected time is different");
//        softAssert.assertAll();
//		
//	}
//	works
//	@Test(priority = 2)
//	public void testDNSConfig() {
//		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//      networkPage= localNetworkPage.clickNetworkTile();
//      networkPage.toFrame();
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