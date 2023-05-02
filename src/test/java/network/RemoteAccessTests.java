package network;

import org.testng.annotations.Test;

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
	}
}
