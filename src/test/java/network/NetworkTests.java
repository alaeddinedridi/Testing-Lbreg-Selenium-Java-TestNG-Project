package network;

import static org.testng.Assert.assertTrue;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.NetworkDataProvider;
import pages.FavoritesPage;
import pages.LocalNetworkPage;
import pages.NetworkPage;
import utils.Log;

public class NetworkTests extends BaseTests {

	//works but showing index out of bounds at the end i have to check why
	@Test(priority = 1)
	public void testStaticDHCP() {
		Log.startTestCase("testStaticDHCP");
		LocalNetworkPage localNetworkPage= favoritesPage.doubleNextPage();
		Log.info("Open network tile");
        networkPage= localNetworkPage.clickNetworkTile();
        networkPage.toFrame();
        Log.info("Adding static device");
        networkPage.addDHCPStatic();
        Log.info("Added static device");
        
        networkPage.switchTab("dns");
        networkPage.switchTab("dhcp");
        
        Log.info("Start asserting");
        SoftAssert softAssert = new SoftAssert();
        Log.info("Check if static device added");
        softAssert.assertTrue(networkPage.findRule("dhcp_static","none"), "Static device not found");
        softAssert.assertAll();
        Log.info("end of asserting");
        
        Log.endTestCase("testStaticDHCP");
	}
	
	// works but it's always checking the first rule so i have to change things
	@Test(priority = 2,dataProvider = "NPATProvider",dataProviderClass = NetworkDataProvider.class)
	public void testNATPATConfig(HashMap<String, String> NPATData) {
		
		Log.startTestCase("testNATPATConfig");
		
		String ruleName=NPATData.get("RuleName");
		String ruleSRCPort=NPATData.get("SrcPort").substring(0, NPATData.get("SrcPort").indexOf('.'));
		String ruleDSTPort=NPATData.get("DstPort").substring(0, NPATData.get("DstPort").indexOf('.'));
		String ruleProtocol=NPATData.get("Protocol");
		String ruleDevice=NPATData.get("Device").replace(',', '.');
		
		    
		networkPage.switchTab("npat");
		Log.info("Creating a NAT/PAT rule :"+ruleName);
		networkPage.createRule("^new^", ruleName, ruleSRCPort, ruleDSTPort,ruleProtocol,ruleDevice);
		Log.info("Created NAT/PAT rule");
		networkPage.switchTab("dns");
		networkPage.switchTab("npat");
		    
		Log.info("Start asserting");
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertTrue(networkPage.findRule("NPAT",ruleName), "NAT/PAT rule 1 not found");
		softAssert.assertAll();
		Log.info("end of assertion");
		
		Log.endTestCase("testNATPATConfig");
	}
	
	//works
	@Test(priority = 6,dataProvider = "DMZProvider",dataProviderClass = NetworkDataProvider.class)
	public void testDMZ(String device) {
		  
		Log.startTestCase("testDMZ");
		networkPage.switchTab("dmz");
		Log.info("selecting device as DMZ");
		networkPage.setDMZ(device);
		Log.info("Adding device to DMZ");
		networkPage.saveWithoutPopup();
		Log.info("Added device to DMZ");
		
		networkPage.switchTab("dyndns");
		networkPage.switchTab("dmz");
		Log.info("Start asserting");
		SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(networkPage.isSetDMZ(device), "DMZ device not found");
        softAssert.assertAll();
        Log.info("end of assertion");
        Log.endTestCase("testDMZ");
	}
//	
//  works
	@Test(priority = 5,dataProvider = "dynDNS",dataProviderClass = NetworkDataProvider.class)
	public void testDynDNSConfig(HashMap<String, String> dyndnsData) {
		
		Log.startTestCase("testDynDNSConfig");
		
		String domain=dyndnsData.get("Domain");
		String username=dyndnsData.get("Username");
		String password=dyndnsData.get("Password");
		
		
        networkPage.switchTab("dyndns");
        Log.info("Creating DynDNS");
        networkPage.createDyndns(domain,username,password);
        Log.info("Created DynDNS");
        networkPage.switchTab("dns");
        networkPage.switchTab("dyndns");
        
        Log.info("Start asserting");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(networkPage.findRule("dynDNS",domain), "DynDNS not found");
        softAssert.assertAll();
        Log.info("end of assertion");
        
        Log.endTestCase("testDynDNSConfig");
	}
//	
//	works
	@Test(priority = 4)
	public void testUpnp() {
		Log.startTestCase("testUpnp");
		
		networkPage.switchTab("upnp");
		Log.info("Set Upnp");
		networkPage.setUpnp();
		Log.info("Saving Upnp");
		networkPage.save("upnp");
		Log.info("Saved Upnp");
		
		Log.info("Start asserting");
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(networkPage.getUpnp(),true, "Verify that upnp was unchecked");
		softAssert.assertAll();
		Log.info("end of assertion");
		
		Log.endTestCase("testUpnp");
	}
//	works
	@Test(priority = 3,dataProvider = "NTPProvider",dataProviderClass = NetworkDataProvider.class)
	public void testNTP(String country) {
		Log.startTestCase("testNTP");
		
		country = country.substring(0, country.indexOf('.'));
		System.out.println("this is country:"+country);
		networkPage.switchTab("ntp");
		
		Log.info("Select time");
		networkPage.setTime(country);
		Log.info("Saving NTP time");
		networkPage.saveWithoutPopup();
		Log.info("Saved NTP time");
		
		networkPage.switchTab("upnp");
		networkPage.switchTab("ntp");
		
		Log.info("Start asserting");
		SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(networkPage.getTime(),country, "Selected time is different");
        softAssert.assertAll();
        Log.info("end of assertion");
        Log.endTestCase("testNTP");
	}
//	works
	@Test(priority = 7)
	public void testDNSConfig() {
		Log.startTestCase("testDNSConfig");
		
        networkPage.switchTab("dns");
        Log.info("Adding DNS");
        networkPage.addDNS(); 
        Log.info("Added DNS");
        networkPage.switchTab("npat");
        networkPage.switchTab("dns");
        
        Log.info("Start asserting");
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertTrue(networkPage.findRule("DNS","aladns"), "DNS name was not set");
        softAssert.assertAll();
        Log.info("end of assertion");
        
        Log.endTestCase("testDNSConfig");
	}
//	
}