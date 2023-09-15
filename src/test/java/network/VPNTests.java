package network;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.VPNDataProvider;
import dataproviders.WifiDataProvider;
import pages.LocalNetworkPage;
import utils.Log;

public class VPNTests extends BaseTests {
	
	@Test(priority = 1,dataProvider = "nomadeVPN",dataProviderClass = VPNDataProvider.class)
	public void testNomadeVPN(String username,String password) {
		
		System.out.println("from excel: "+username);
		System.out.println("from excel: "+password);
		
		Log.startTestCase("testNomadeVPN");
		
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
		vpnPage= localNetworkPage.clickVPNTile();
		vpnPage.addUser();
		Log.info("Entering username : "+username);
		vpnPage.enterUsername(username);
		Log.info("Entering password : "+password);
		vpnPage.enterPassword(password);
		Log.info("Confirming password : "+password);
		vpnPage.enterConfirmPassword(password);
		Log.info("Create nomade");
		vpnPage.createNomade();
		Log.info("Enable nomade status");
		vpnPage.EnableNomadeStatus();
		vpnPage.switchTab("site");
		vpnPage.switchTab("nomade");
		
		Log.info("Start asserting nomade VPN config");
		
		SoftAssert softAssert = new SoftAssert();
		Log.info("Does Nomade VPN user exist ? "+vpnPage.findUser(username));
        softAssert.assertTrue(vpnPage.findUser(username), "Nomade VPN user not found");
        softAssert.assertAll();
        
        Log.info("End of asserting Nomade VPN config");
        
        Log.endTestCase("testNomadeVPN");
	}
	
	@Test(priority = 2,dataProvider = "siteVPN",dataProviderClass = VPNDataProvider.class)
	public void testSite2SiteVPN(HashMap<String, String> VPNData) {
		
//		System.out.println("from excel: "+VPNData.get("SiteName"));
//		System.out.println("from excel: "+VPNData.get("RemoteSiteAddr"));
//		System.out.println("from excel: "+VPNData.get("RemoteSiteNetworkAddr"));
//		System.out.println("from excel: "+VPNData.get("RemoteEquipment"));
		Log.startTestCase("testSite2SiteVPN");
		
		String siteName=VPNData.get("SiteName");
		String RemoteSiteAddr=VPNData.get("RemoteSiteAddr");
		String RemoteSiteNetworkAddr=VPNData.get("RemoteSiteNetworkAddr");
		String RemoteEquipment=VPNData.get("RemoteEquipment");
		
		vpnPage.switchTab("site");
		vpnPage.addUser();
		Log.info("Entering site name :"+siteName);
		vpnPage.enterSiteName(siteName);
		Log.info("Entering remote site address :"+RemoteSiteAddr);
		vpnPage.enterRemoteAddress(RemoteSiteAddr);
		Log.info("Entering remote site network address :"+RemoteSiteNetworkAddr);
		vpnPage.enterRemoteNetworkIP(RemoteSiteNetworkAddr);
		Log.info("Generating shared key");
		vpnPage.generateSharedKey();
		Log.info("Select remote equipment :"+RemoteEquipment);
		vpnPage.selectRemoteEquipment(RemoteEquipment);
		vpnPage.addSite();
		Log.info("Created site");
		
		vpnPage.switchTab("nomade");
		vpnPage.switchTab("site");
		
		Log.info("Start asserting vpn site config");
		SoftAssert softAssert = new SoftAssert();
		Log.info("Check if VPN site user was created");
		softAssert.assertTrue(vpnPage.findUser(siteName), "VPN user not found");
		softAssert.assertAll();
		Log.info("End of asserting vpn site config");
		
		
		Log.endTestCase("testSite2SiteVPN");
	}
	
}