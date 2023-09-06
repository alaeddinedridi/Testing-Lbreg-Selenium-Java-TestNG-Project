package network;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.RemoteAccessDataProvider;
import dataproviders.VPNDataProvider;
import pages.LocalNetworkPage;


// works fine 


public class RemoteAccessTests extends BaseTests{
	
	@Test(priority=1,dataProvider = "remoteAccess",dataProviderClass = RemoteAccessDataProvider.class)
	public void testRemoteAccess(HashMap<String, String> RAData) {
		
		String user=RAData.get("User");
		String password=RAData.get("Password");
		String port=RAData.get("Port").substring(0,RAData.get("Port").indexOf('.'));
		
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        remoteAccessPage= localNetworkPage.clickRemoteAccessTile();
        remoteAccessPage.toFrame();
        remoteAccessPage.EnableRemoteAccess();
        remoteAccessPage.enterUser(user);
        remoteAccessPage.enterPassword(password);
        remoteAccessPage.enterPort(port);
        remoteAccessPage.create();
        
        
        // we have to change the test here for example test that there's an ip address that appears
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(remoteAccessPage.isRemoteAccessEnabled(), "Remote access is disabled"); 
        softAssert.assertEquals(remoteAccessPage.getUsername(), user, "Remote access username is different");
        softAssert.assertEquals(remoteAccessPage.getPassword(), password, "Remote access password is different");
        softAssert.assertEquals(remoteAccessPage.getPort(), port, "Remote access port is different");
        softAssert.assertAll();
        
	}
}