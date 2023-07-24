package network;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import pages.LocalNetworkPage;

public class RemoteAccessTests extends BaseTests{
	
	@Test(priority=1)
	public void testRemoteAccess() {
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        remoteAccessPage= localNetworkPage.clickRemoteAccessTile();
        remoteAccessPage.toFrame();
        remoteAccessPage.EnableRemoteAccess();
        remoteAccessPage.enterUser(RA_USER);
        remoteAccessPage.enterPassword(RA_PASSWORD);
        remoteAccessPage.enterPort(RA_PORT);
        remoteAccessPage.create();
        
        
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(remoteAccessPage.isRemoteAccessEnabled(), "Remote access is disabled"); 
        softAssert.assertEquals(remoteAccessPage.getUsername(), RA_USER, "Remote access username is different");
        softAssert.assertEquals(remoteAccessPage.getPassword(), RA_PASSWORD, "Remote access password is different");
        softAssert.assertEquals(remoteAccessPage.getPort(), RA_PORT, "Remote access port is different");
        softAssert.assertAll();
        
	}
}