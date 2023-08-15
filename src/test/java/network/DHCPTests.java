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
        networkPage.setBoardIPRange(DHCP_BOARD_IP,DHCP_START_IP, DHCP_END_IP);
        networkPage.save("dhcp");
        networkPage.switchTab("dyndns");
        networkPage.switchTab("dhcp");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(networkPage.getBoardIPRange(DHCP_BOARD_IP,DHCP_START_IP, DHCP_END_IP), "Board IP range is different, check it!");
        softAssert.assertAll();
	}
}
