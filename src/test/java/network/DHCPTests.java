package network;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.NetworkDataProvider;
import dataproviders.VPNDataProvider;
import pages.LocalNetworkPage;
import pages.NetworkPage;
import utils.Log;


// working fine

public class DHCPTests extends BaseTests{
	@Test(dataProvider = "DHCPProvider",dataProviderClass = NetworkDataProvider.class)
	public void testDHCPConfig(HashMap<String, String>DHCPData) {
		
		Log.startTestCase("testDHCPConfig");
		
        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        Log.info("Open network tile");
        NetworkPage networkPage= localNetworkPage.clickNetworkTile();
        networkPage.toFrame();
        Log.info("Set board IP and board IP range");
        networkPage.setBoardIPRange(DHCPData.get("BoardIP"),DHCPData.get("StartIP"), DHCPData.get("EndIP"));
        Log.info("Saving");
        networkPage.save("dhcp");
        Log.info("Saved");
        networkPage.switchTab("dyndns");
        networkPage.switchTab("dhcp");
        
        Log.info("Start asserting");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(networkPage.getBoardIPRange(DHCPData.get("BoardIP"),DHCPData.get("StartIP"), DHCPData.get("EndIP")), "Board IP range is different, check it!");
        softAssert.assertAll();
        Log.info("end of assertion");
        
        Log.endTestCase("testDHCPConfig");
	}
}
