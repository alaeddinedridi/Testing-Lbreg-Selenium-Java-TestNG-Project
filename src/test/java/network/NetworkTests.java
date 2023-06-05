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
	
	@Test(priority = 1)
	public void testNATPATConfig() {
        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        networkPage= localNetworkPage.clickNetworkTile();
        networkPage.toFrame();
        networkPage.switchTab("npat");
        networkPage.createRule("^new^", "test1", "6701", "6701","tcp","192.168.1.100");
        networkPage.createRule("^new^", "test2", "6702", "6702","udp","192.168.1.100");
        networkPage.createRule("^new^", "test3", "6703", "6703","tcp,udp","192.168.1.100");
        networkPage.switchTab("dns");
        networkPage.switchTab("npat");
	}
	
	@Test(priority = 6)
	public void testDNSConfig() {
        networkPage.switchTab("dns");
        networkPage.addDNS("aladns");  
        networkPage.switchTab("npat");
        networkPage.switchTab("dns");
	}
	

	@Test(priority = 5)
	public void testDynDNSConfig() {
        networkPage.switchTab("dyndns");
        networkPage.createDyndns("test.dyndns.org","test","test");
        networkPage.switchTab("dns");
        networkPage.switchTab("dyndns");
	}
	
	
	@Test(priority = 4)
	public void testUpnp() {
		networkPage.switchTab("upnp");
		networkPage.setUpnp();
		networkPage.save("upnp");
	}
	
	@Test(priority = 3)
	public void testNTP() {
		networkPage.switchTab("ntp");
		networkPage.setTime("31");
		networkPage.saveWithoutPopup();
	}
	
	@Test(priority = 2)
	public void tesDMZ() {
		networkPage.switchTab("dmz");
		networkPage.setDMZ("Device-20");
		networkPage.saveWithoutPopup();
	}
	
}
