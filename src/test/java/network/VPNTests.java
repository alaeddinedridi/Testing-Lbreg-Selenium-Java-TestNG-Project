package network;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.VPNDataProvider;
import dataproviders.WifiDataProvider;
import pages.LocalNetworkPage;

public class VPNTests extends BaseTests {
	
	@Test(priority = 1,dataProvider = "nomadeVPN",dataProviderClass = VPNDataProvider.class)
	public void testNomadeVPN(String username,String password) {
		
		System.out.println("from excel: "+username);
		System.out.println("from excel: "+password);
		
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
		vpnPage= localNetworkPage.clickVPNTile();
		vpnPage.addUser();
		vpnPage.enterUsername(username);
		vpnPage.enterPassword(password);
		vpnPage.enterConfirmPassword(password);
		vpnPage.createNomade();
		vpnPage.EnableNomadeStatus();
		vpnPage.switchTab("site");
		vpnPage.switchTab("nomade");
		
		
		SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(vpnPage.findUser(username), "Nomade VPN user not found");
        softAssert.assertAll();
	}
	
	@Test(priority = 2,dataProvider = "siteVPN",dataProviderClass = VPNDataProvider.class)
	public void testSite2SiteVPN(HashMap<String, String> VPNData) {
		
//		System.out.println("from excel: "+VPNData.get("SiteName"));
//		System.out.println("from excel: "+VPNData.get("RemoteSiteAddr"));
//		System.out.println("from excel: "+VPNData.get("RemoteSiteNetworkAddr"));
//		System.out.println("from excel: "+VPNData.get("RemoteEquipment"));
		
		String siteName=VPNData.get("SiteName");
		String RemoteSiteAddr=VPNData.get("RemoteSiteAddr");
		String RemoteSiteNetworkAddr=VPNData.get("RemoteSiteNetworkAddr");
		String RemoteEquipment=VPNData.get("RemoteEquipment");
		
		vpnPage.switchTab("site");
		vpnPage.addUser();
		vpnPage.enterSiteName(siteName);
		vpnPage.enterRemoteAddress(RemoteSiteAddr);
		vpnPage.enterRemoteNetworkIP(RemoteSiteNetworkAddr);
		vpnPage.generateSharedKey();
		vpnPage.selectRemoteEquipment(RemoteEquipment);
		vpnPage.addSite();
		
		vpnPage.switchTab("nomade");
		vpnPage.switchTab("site");
		
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertTrue(vpnPage.findUser(siteName), "VPN user not found");
		softAssert.assertAll();
      
	}
	
}