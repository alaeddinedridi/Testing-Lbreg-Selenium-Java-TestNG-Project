package network;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import pages.LocalNetworkPage;

public class VPNTests extends BaseTests {
	
	@Test(priority = 1)
	public void testNomadeVPN() {
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
		vpnPage= localNetworkPage.clickVPNTile();
		vpnPage.addUser();
		vpnPage.enterUsername("ALAVPN");
		vpnPage.enterPassword("Test@1234");
		vpnPage.enterConfirmPassword("Test@1234");
		vpnPage.createNomade();
		vpnPage.EnableNomadeStatus();
		vpnPage.switchTab("site");
		vpnPage.switchTab("nomade");
		
		
		SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(vpnPage.findUser("ALAVPN"), "Nomade VPN user not found");
        softAssert.assertAll();
	}
	
	@Test(priority = 2)
	public void testSite2SiteVPN() {
		
		vpnPage.switchTab("site");
		vpnPage.addUser();
		vpnPage.enterSiteName("ALAVPN");
		vpnPage.enterRemoteAddress("172.16.33.151");
		vpnPage.enterRemoteNetworkIP("192.168.3.0/24");
		vpnPage.generateSharedKey();
		vpnPage.selectRemoteEquipment("s2s-dfault");
		vpnPage.addSite();
		
		vpnPage.switchTab("nomade");
		vpnPage.switchTab("site");
		
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertTrue(vpnPage.findUser("ALAVPN"), "VPN user not found");
		softAssert.assertAll();
      
	}
	
}
