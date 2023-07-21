package network;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import pages.LocalNetworkPage;
import pages.NetworkPage;

public class DHCPTests extends BaseTests{
	@Test
	public void testDHCPConfig() {
        LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
        NetworkPage networkPage= localNetworkPage.clickNetworkTile();
        networkPage.toFrame();
        networkPage.setBoardIPRange("192.168.1.1","192.168.1.45", "192.168.1.190");
        networkPage.save("dhcp");
        networkPage.switchTab("dyndns");
        networkPage.switchTab("dhcp");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(networkPage.getBoardIPRange("192.168.1.1","192.168.1.45", "192.168.1.190"), "Board IP range is different, check it!");
        softAssert.assertAll();
	}
}
