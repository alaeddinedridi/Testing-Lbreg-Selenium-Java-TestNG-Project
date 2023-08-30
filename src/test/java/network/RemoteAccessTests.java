package network;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.RemoteAccessDataProvider;
import dataproviders.VPNDataProvider;
import pages.LocalNetworkPage;

public class RemoteAccessTests extends BaseTests{
	
	@Test(priority=1,dataProvider = "remoteAccess",dataProviderClass = RemoteAccessDataProvider.class)
	public void testRemoteAccess(HashMap<String, String> RAData) {
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        remoteAccessPage= localNetworkPage.clickRemoteAccessTile();
        remoteAccessPage.toFrame();
        remoteAccessPage.EnableRemoteAccess();
        remoteAccessPage.enterUser(RAData.get("User"));
        remoteAccessPage.enterPassword(RAData.get("Password"));
        remoteAccessPage.enterPort(RAData.get("Port"));
        remoteAccessPage.create();
        
        
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(remoteAccessPage.isRemoteAccessEnabled(), "Remote access is disabled"); 
        softAssert.assertEquals(remoteAccessPage.getUsername(), RAData.get("User"), "Remote access username is different");
        softAssert.assertEquals(remoteAccessPage.getPassword(), RAData.get("Password"), "Remote access password is different");
        softAssert.assertEquals(remoteAccessPage.getPort(), RAData.get("Port"), "Remote access port is different");
        softAssert.assertAll();
        
	}
}