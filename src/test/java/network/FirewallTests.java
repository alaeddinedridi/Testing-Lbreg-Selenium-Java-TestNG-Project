package network;

import org.testng.annotations.Test;

import base.BaseTests;
import pages.FirewallPage;
import pages.LocalNetworkPage;
import pages.NetworkPage;

public class FirewallTests extends BaseTests {

	
@Test
public void testSecurityLevel() {
	LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
	FirewallPage firewallPage= localNetworkPage.clickFirewallTile();
	firewallPage.toFrame();
	firewallPage.chooseSecurityLevel("custom");
	firewallPage.saveSecLevel();
	
}

}
