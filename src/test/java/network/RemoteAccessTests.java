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
        remoteAccessPage.enterUser("ALA");
        remoteAccessPage.enterPassword("Test@1234");
        remoteAccessPage.enterPort("10544");
        remoteAccessPage.create();
        
        
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(remoteAccessPage.isRemoteAccessEnabled(), "Remote access is disabled"); 
        softAssert.assertEquals(remoteAccessPage.getUsername(), "ALA", "Remote access username is different");
        softAssert.assertEquals(remoteAccessPage.getPassword(), "Test@1234", "Remote access password is different");
        softAssert.assertEquals(remoteAccessPage.getPort(), "10544", "Remote access port is different");
        softAssert.assertAll();
        
	}
}
