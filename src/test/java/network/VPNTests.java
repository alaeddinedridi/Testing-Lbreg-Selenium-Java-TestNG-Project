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
		vpnPage.enterUsername(VPN_USERNAME);
		vpnPage.enterPassword(VPN_PASSWORD);
		vpnPage.enterConfirmPassword(VPN_PASSWORD);
		vpnPage.createNomade();
		vpnPage.EnableNomadeStatus();
		vpnPage.switchTab("site");
		vpnPage.switchTab("nomade");
		
		
		SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(vpnPage.findUser(VPN_USERNAME), "Nomade VPN user not found");
        softAssert.assertAll();
	}
	
	@Test(priority = 2)
	public void testSite2SiteVPN() {
		
		vpnPage.switchTab("site");
		vpnPage.addUser();
		vpnPage.enterSiteName(VPN_SITE_NAME);
		vpnPage.enterRemoteAddress(VPN_REMOTE_SITE_PUBLIC_ADDR);
		vpnPage.enterRemoteNetworkIP(VPN_REMOTE_SITE_NETWORK_ADDR);
		vpnPage.generateSharedKey();
		vpnPage.selectRemoteEquipment(VPN_SITE_REMOTE_EQUIPMENT);
		vpnPage.addSite();
		
		vpnPage.switchTab("nomade");
		vpnPage.switchTab("site");
		
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertTrue(vpnPage.findUser(VPN_SITE_NAME), "VPN user not found");
		softAssert.assertAll();
      
	}
	
}