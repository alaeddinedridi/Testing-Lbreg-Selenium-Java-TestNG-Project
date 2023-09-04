package network;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.NetworkDataProvider;
import dataproviders.VPNDataProvider;
import pages.LocalNetworkPage;
import pages.NetworkPage;


// working fine

public class DHCPTests extends BaseTests{
	@Test(dataProvider = "DHCPProvider",dataProviderClass = NetworkDataProvider.class)
	public void testDHCPConfig(HashMap<String, String>DHCPData) {
        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        NetworkPage networkPage= localNetworkPage.clickNetworkTile();
        networkPage.toFrame();
        networkPage.setBoardIPRange(DHCPData.get("BoardIP"),DHCPData.get("StartIP"), DHCPData.get("EndIP"));
        networkPage.save("dhcp");
        networkPage.switchTab("dyndns");
        networkPage.switchTab("dhcp");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(networkPage.getBoardIPRange(DHCPData.get("BoardIP"),DHCPData.get("StartIP"), DHCPData.get("EndIP")), "Board IP range is different, check it!");
        softAssert.assertAll();
	}
}
