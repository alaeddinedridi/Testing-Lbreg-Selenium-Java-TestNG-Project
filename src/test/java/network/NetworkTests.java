package network;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import pages.FavoritesPage;
import pages.LocalNetworkPage;
import pages.NetworkPage;

public class NetworkTests extends BaseTests {

	@Test(priority = 1)
	public void testStaticDHCP() {
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        networkPage= localNetworkPage.clickNetworkTile();
        networkPage.toFrame();
        networkPage.addDHCPStatic();
        
        networkPage.switchTab("dns");
        networkPage.switchTab("dhcp");
        
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.findRule("NPAT","test1"), "NAT/PAT rule 1 not found");
//        softAssert.assertAll();
	}
	
//	@Test(priority = 1)
//	public void testNATPATConfig() {
//        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//        networkPage= localNetworkPage.clickNetworkTile();
//        networkPage.toFrame();
//        networkPage.switchTab("npat");
//        networkPage.createRule("^new^", "test1", "6701", "6701","tcp","192.168.1.100");
//        networkPage.createRule("^new^", "test2", "6702", "6702","udp","192.168.1.100");
//        networkPage.createRule("^new^", "test3", "6703", "6703","tcp,udp","192.168.1.100");
//        networkPage.switchTab("dns");
//        networkPage.switchTab("npat");
//        
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.findRule("NPAT","test1"), "NAT/PAT rule 1 not found");
//        softAssert.assertTrue(networkPage.findRule("NPAT","test2"), "NAT/PAT rule 2 not found");
//        softAssert.assertTrue(networkPage.findRule("NPAT","test3"), "NAT/PAT rule 3 not found");
//        softAssert.assertAll();
//	}
//	
//	@Test(priority = 6)
//	public void testDMZ() {
//		networkPage.switchTab("dmz");
//		networkPage.setDMZ("Device-20");
//		networkPage.saveWithoutPopup();
//		
//		networkPage.switchTab("dyndns");
//		networkPage.switchTab("dmz");
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.isSetDMZ("Device-20"), "DMZ device not found");
//        softAssert.assertAll();
//	}
//	
//
//	@Test(priority = 5)
//	public void testDynDNSConfig() {
//        networkPage.switchTab("dyndns");
//        networkPage.createDyndns("test.dyndns.org","test","test");
//        networkPage.switchTab("dns");
//        networkPage.switchTab("dyndns");
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.findRule("dynDNS","test.dyndns.org"), "DynDNS not found");
//        softAssert.assertAll();
//	}
//	
//	
//	@Test(priority = 4)
//	public void testUpnp() {
//		networkPage.switchTab("upnp");
//		networkPage.setUpnp();
//		networkPage.save("upnp");
//	}
//	
//	@Test(priority = 3)
//	public void testNTP() {
//		networkPage.switchTab("ntp");
//		networkPage.setTime("31");
//		networkPage.saveWithoutPopup();
//		
//		networkPage.switchTab("upnp");
//		
//		SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(networkPage.getTime(),"31", "Selected time is different");
//        softAssert.assertAll();
//		
//	}
//	
//	@Test(priority = 2)
//	public void testDNSConfig() {
//        networkPage.switchTab("dns");
//        networkPage.addDNS("aladns");  
//        networkPage.switchTab("npat");
//        networkPage.switchTab("dns");
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertTrue(networkPage.findRule("DNS","aladns"), "DNS name was not set");
//        softAssert.assertAll();
//	}
	
}