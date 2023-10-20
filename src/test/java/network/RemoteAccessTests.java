package network;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.RemoteAccessDataProvider;
import dataproviders.VPNDataProvider;
import pages.LocalNetworkPage;
import utils.Log;


// works fine 


public class RemoteAccessTests extends BaseTests{
	
	@Test(priority=1,dataProvider = "remoteAccess",dataProviderClass = RemoteAccessDataProvider.class)
	public void testRemoteAccess(HashMap<String, String> RAData) {
		
		String user=RAData.get("User");
		String password=RAData.get("Password");
		String port=RAData.get("Port").substring(0,RAData.get("Port").indexOf('.'));
		
		Log.startTestCase("testRemoteAccess");

		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        remoteAccessPage= localNetworkPage.clickRemoteAccessTile();
        remoteAccessPage.toFrame();
        Log.info("Enable remote access");
        remoteAccessPage.EnableRemoteAccess();
        Log.info("Entering username : "+user);
        remoteAccessPage.enterUser(user);
        Log.info("Entering password : "+password);
        remoteAccessPage.enterPassword(password);
        Log.info("Entering port : "+port);
        remoteAccessPage.enterPort(port);
        Log.info("Saving remote access config");
        remoteAccessPage.create();
        Log.info("Saved remote access config");
        
        
        Log.info("Start asserting remote access config");
        // we have to change the test here for example test that there's an ip address that appears
        SoftAssert softAssert = new SoftAssert();
        Log.info("is remote access enabled ? "+remoteAccessPage.isRemoteAccessEnabled());
        softAssert.assertTrue(remoteAccessPage.isRemoteAccessEnabled(), "Remote access is disabled"); 
        Log.info("is remote access user: "+user+" equal to: "+remoteAccessPage.getUsername());
        softAssert.assertEquals(remoteAccessPage.getUsername(), user, "Remote access username is different");
//        Log.info("is remote access password: "+password+" equal to: "+remoteAccessPage.getPassword());
//        softAssert.assertEquals(remoteAccessPage.getPassword(), password, "Remote access password is different");
        Log.info("is remote access port: "+port+" equal to: "+remoteAccessPage.getPort());
        softAssert.assertEquals(remoteAccessPage.getPort(), port, "Remote access port is different");
        softAssert.assertAll();
        Log.info("End of asserting remote access config");
        
        
        Log.endTestCase("testRemoteAccess");
	}
}