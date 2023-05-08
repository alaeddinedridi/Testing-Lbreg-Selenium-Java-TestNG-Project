package wifi;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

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
//        // here we set values both or 2
//        wifiBandPage = wifiPage.configWifi2G("2");
//        wifiBandPage.setWifiSSID("REG-ALA-2.4G","2G");
//        wifiBandPage.setWifiPassword("dridi@1234","2G");
//        wifiBandPage.setSeperateBands("0");
//        wifiBandPage.advancedParams();
//        wifiBandPage.setSecurityType("wpa2p");
//        wifiBandPage.setChannel("6","2");
//        wifiBandPage.setStandardMode("bgn","2");
//        wifiBandPage.setWPS("pushbutton");
//        wifiBandPage.save();
////        wifiPage.toFrame();
//        wifiPage.configWifi2G("2");
//        wifiBandPage.advancedParams();
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(wifiBandPage.getWifiSSID(), "REG-ALA-2.4G", "WiFi  2.4GHz SSID is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWifiPassword(), "dridi@1234", "WiFi  2.4GHz password is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getSecurityType(), "wpa2p", "WiFi  2.4GHz Security type is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWifiChannel("2"), "6", "WiFi 2.4GHz channel is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getStandardMode("2"), "bgn", "WiFi 2.4GHz standard mode is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWPS(), "pushbutton", "WiFi 2.4GHz WPS mode is not the same as configured");
//        softAssert.assertAll();
	}
//   
//	@Test(priority=2)
//    public void testWifi5G(){
//		wifiBandPage.goBack();
//		wifiBandPage = wifiPage.configWifi5G();
//        wifiBandPage.setWifiSSID("REG-ALA-5G","5G");
//        wifiBandPage.setWifiPassword("dridi@12345","5G");
//        wifiBandPage.setSeperateBands("0");
//        wifiBandPage.advancedParams();
//        wifiBandPage.setSecurityType("wpa2p");
//        wifiBandPage.setChannel("36","5");
//        wifiBandPage.setStandardMode("ac","5");
//        wifiBandPage.setWPS("pushbutton");
//        wifiBandPage.save();
//        wifiPage.configWifi5G();
//        wifiBandPage.advancedParams();
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(wifiBandPage.getWifiSSID(), "REG-ALA-5G", "WiFi  5GHz SSID is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWifiPassword(), "dridi@12345", "WiFi  5GHz password is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getSecurityType(), "wpa2p", "WiFi  5GHz Security type is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWifiChannel("5"), "36", "WiFi 5GHz channel is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getStandardMode("5"), "ac", "WiFi 5GHz standard mode is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWPS(), "pushbutton", "WiFi 5GHz WPS mode is not the same as configured");
//        softAssert.assertAll();
//	}
   
	@Test(priority=2)
	public void testWifiGuest() {
//		wifiBandPage.goBack();
		wifiBandPage = wifiPage.configWifiGuest();
		wifiBandPage.enableGuestWifi();
		wifiBandPage.setWifiSSID("REG-ALA-Guest","guest");
		wifiBandPage.setSecurityType("wpa2p","guest");
		wifiBandPage.setWifiPassword("test@guest", "guest");
		wifiBandPage.setGuestWifiDuration("0");
		wifiBandPage.saveWithPopup();
	}
}
