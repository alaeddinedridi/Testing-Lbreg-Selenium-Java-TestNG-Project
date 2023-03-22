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
//		loginPage.setPassword("test1234");
//        FavoritesPage favoritesPage = loginPage.clickLoginButton();
//        assertTrue(favoritesPage.isLoggedin(), "Sorry you are not logged in");
//        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//        NetworkPage networkPage= localNetworkPage.clickNetworkTile();
//        networkPage.toFrame();
//        networkPage.setBoardIP("192.168.3.1");
//        networkPage.setFirstIP("192.168.3.10");
//        networkPage.setLastIP("192.168.3.180");
//        networkPage.save();
//        networkPage.addDHCPStatic();
//	}
	
//	@Test
//	public void testNATPATConfig() {
//		loginPage.setPassword("test1234");
//        FavoritesPage favoritesPage = loginPage.clickLoginButton();
//        assertTrue(favoritesPage.isLoggedin(), "Sorry you are not logged in");
//        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//        NetworkPage networkPage= localNetworkPage.clickNetworkTile();
//        networkPage.toFrame();
//        networkPage.switchTab("npat");
//        networkPage.createRule("^new^", "test1", "6701", "6701","tcp","192.168.1.100");
//	}
//	
//	@Test
//	public void testDNSConfig() {
//		loginPage.setPassword("test1234");
//        FavoritesPage favoritesPage = loginPage.clickLoginButton();
//        assertTrue(favoritesPage.isLoggedin(), "Sorry you are not logged in");
//        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
//        NetworkPage networkPage= localNetworkPage.clickNetworkTile();
//        networkPage.toFrame();
//        networkPage.switchTab("dns");
//        networkPage.addDNS("so");
//	}
//	

	@Test
	public void testDynDNSConfig() {
		loginPage.setPassword("test1234");
        FavoritesPage favoritesPage = loginPage.clickLoginButton();
        assertTrue(favoritesPage.isLoggedin(), "Sorry you are not logged in");
        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        NetworkPage networkPage= localNetworkPage.clickNetworkTile();
        networkPage.toFrame();
        networkPage.switchTab("dyndns");
        networkPage.createDyndns("test.dyndns.org","test","test");
	}
	
	
}
