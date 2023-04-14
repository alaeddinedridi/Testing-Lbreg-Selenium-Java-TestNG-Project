package wifi;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import base.BaseTests;
import pages.FavoritesPage;
import pages.WifiBandPage;
import pages.WifiPage;

public class WifiTests extends BaseTests{
	
	WifiPage wifiPage;
	WifiBandPage wifiBandPage;
	
	@Test(priority = 1)
    public void testWifi24G(){
      
        favoritesPage.nextPage();
        wifiPage=favoritesPage.clickOnWifiTile();
        wifiPage.toFrame();
        // here we set values both or 2
        wifiBandPage = wifiPage.configWifi2G("2");
        wifiBandPage.setWifiSSID("REG-ALA-2.4G");
        wifiBandPage.setWifiPassword("dridi@1234");
        wifiBandPage.setSeperateBands("0");
        wifiBandPage.advancedParams();
        wifiBandPage.setSecurityType("wpa2p");
        wifiBandPage.setChannel("6","2");
        wifiBandPage.setStandardMode("bgn","2");
        wifiBandPage.setWPS("pushbutton");
        wifiBandPage.save();
//        wifiPage.toFrame();
        wifiPage.configWifi2G("2");
        wifiBandPage.advancedParams();
//        assertEquals(wifiBandPage.getWifiSSID(), "REG-ALA-2.4G", "WiFi SSID is not the same as configured");
//        assertEquals(wifiBandPage.getWifiPassword(), "dridi@1234", "WiFi password is not the same as configured");
        System.out.println(wifiBandPage.getWifiSSID());
        System.out.println(wifiBandPage.getWifiPassword());
	}
   
//	@Test(priority=2)
//    public void testWifi5G(){
//		wifiBandPage.goBack();
//		wifiBandPage = wifiPage.configWifi5G();
//        wifiBandPage.setWifiSSID("REG-ALA-5G");
//        wifiBandPage.setWifiPassword("dridi@12345");
//        wifiBandPage.setSeperateBands("0");
//        wifiBandPage.advancedParams();
//        wifiBandPage.setSecurityType("wpa2p");
//        wifiBandPage.setChannel("36","5");
//        wifiBandPage.setStandardMode("ac","5");
//        wifiBandPage.setWPS("pushbutton");
//        wifiBandPage.save();
//        wifiPage.configWifi5G();
//        wifiBandPage.advancedParams();
//	}
   
}
