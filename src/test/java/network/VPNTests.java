package network;

import org.testng.annotations.Test;

import base.BaseTests;
import pages.LocalNetworkPage;

public class VPNTests extends BaseTests {
	
	@Test(priority = 1)
	public void testSite2SiteVPN() {
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
		vpnPage= localNetworkPage.clickVPNTile();
		vpnPage.addUser();
		vpnPage.enterUsername("ALAVPN");
		vpnPage.enterPassword("Test@1234");
		vpnPage.enterConfirmPassword("Test@1234");
		vpnPage.createNomade();
		vpnPage.toggleNomadeStatus();
	}
	
	
}
