package network;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import base.BaseTests;
import pages.FavoritesPage;
import pages.LocalNetworkPage;
import pages.NetworkPage;

public class NetworkTests extends BaseTests {


	
//	@Test
//	public void testDHCPConfig() {
//        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//        NetworkPage networkPage= localNetworkPage.clickNetworkTile();
//        networkPage.toFrame();
//        networkPage.setBoardIP("192.168.3.1");
//        networkPage.setFirstIP("192.168.3.10");
//        networkPage.setLastIP("192.168.3.180");
//        networkPage.save();
//        networkPage.addDHCPStatic();
//	}
	
//	@Test(priority = 1)
//	public void testNATPATConfig() {
//        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//        networkPage= localNetworkPage.clickNetworkTile();
//        networkPage.toFrame();
//        networkPage.switchTab("npat");
//        networkPage.createRule("^new^", "test1", "6701", "6701","tcp","192.168.1.100");
//        networkPage.switchTab("dns");
//        networkPage.switchTab("npat");
//	}
//	
	@Test(priority = 1)
	public void testDNSConfig() {
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
		NetworkPage networkPage= localNetworkPage.clickNetworkTile();
		networkPage.toFrame();
        networkPage.switchTab("dns");
        networkPage.addDNS("so");  
        networkPage.switchTab("npat");
        networkPage.switchTab("dns");
        networkPage.addDNS("so");  
	}
//	

//	@Test(priority = 5)
//	public void testDynDNSConfig() {
//        networkPage.switchTab("dyndns");
//        networkPage.createDyndns("test.dyndns.org","test","test");
//        networkPage.switchTab("dns");
//        networkPage.switchTab("dyndns");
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
//	}
//	
//	@Test(priority = 2)
//	public void tesDMZ() {
//		networkPage.switchTab("dmz");
//		networkPage.setDMZ("PC-20");
//		networkPage.saveWithoutPopup();
//	}
	
}
