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
        // here we set values both or 2
        wifiBandPage = wifiPage.configWifi2G("both");
        wifiBandPage.setWifiSSID(WIFI_24G_SSID,WIFI_BAND_24G);
        wifiBandPage.setWifiPassword(WIFI_24G_PASSWORD,WIFI_BAND_24G);
        wifiBandPage.setSeperateBands(WIFI_24G_SEPERATE_BANDS);
        wifiBandPage.advancedParams();
        wifiBandPage.setSecurityType(WIFI_24G_SECURITY_TYPE,WIFI_BAND_24G);
        wifiBandPage.setChannel(WIFI_24G_CHANNEL,WIFI_BAND_24G);
        wifiBandPage.setStandardMode(WIFI_24G_STANDARD_MODE,WIFI_BAND_24G);
        wifiBandPage.setWPS(WIFI_24G_WPS);
        wifiBandPage.save();
//        wifiPage.toFrame();
        wifiPage.configWifi2G("2");
        wifiBandPage.advancedParams();
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(wifiBandPage.getWifiSSID(WIFI_BAND_24G), WIFI_24G_SSID, "WiFi  2.4GHz SSID is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWifiPassword(WIFI_BAND_24G), WIFI_24G_PASSWORD, "WiFi  2.4GHz password is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getSecurityType(WIFI_BAND_24G), WIFI_24G_SECURITY_TYPE, "WiFi  2.4GHz Security type is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWifiChannel(WIFI_BAND_24G), WIFI_24G_CHANNEL, "WiFi 2.4GHz channel is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getStandardMode(WIFI_BAND_24G), WIFI_24G_STANDARD_MODE, "WiFi 2.4GHz standard mode is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWPS(), WIFI_24G_WPS, "WiFi 2.4GHz WPS mode is not the same as configured");
        softAssert.assertAll();
	}
   
	@Test(priority=2)
    public void testWifi5G(){
		wifiBandPage.goBack();
		wifiBandPage = wifiPage.configWifi5G();
        wifiBandPage.setWifiSSID(WIFI_5G_SSID,WIFI_BAND_5G);
        wifiBandPage.setWifiPassword(WIFI_5G_PASSWORD,WIFI_BAND_5G);
        wifiBandPage.setSeperateBands(WIFI_5G_SEPERATE_BANDS);
        wifiBandPage.advancedParams();
        wifiBandPage.setSecurityType(WIFI_5G_SECURITY_TYPE,WIFI_BAND_5G);
        wifiBandPage.setChannel(WIFI_5G_CHANNEL,WIFI_BAND_5G);
        wifiBandPage.setStandardMode(WIFI_5G_STANDARD_MODE,WIFI_BAND_5G);
        wifiBandPage.setWPS(WIFI_5G_WPS);
        wifiBandPage.save();
        wifiPage.configWifi5G();
        wifiBandPage.advancedParams();
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(wifiBandPage.getWifiSSID(WIFI_BAND_5G), WIFI_5G_SSID, "WiFi  5GHz SSID is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWifiPassword(WIFI_BAND_5G), WIFI_5G_PASSWORD, "WiFi  5GHz password is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getSecurityType(WIFI_BAND_5G), WIFI_5G_SECURITY_TYPE, "WiFi  5GHz Security type is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWifiChannel(WIFI_BAND_5G), WIFI_5G_CHANNEL, "WiFi 5GHz channel is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getStandardMode(WIFI_BAND_5G), WIFI_5G_STANDARD_MODE, "WiFi 5GHz standard mode is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWPS(), WIFI_5G_WPS, "WiFi 5GHz WPS mode is not the same as configured");
        softAssert.assertAll();
	}
   
	@Test(priority=3)
	public void testWifiGuest() {
		wifiBandPage.goBack();
		wifiBandPage = wifiPage.configWifiGuest();
		wifiBandPage.enableGuestWifi();
		wifiBandPage.setWifiSSID(WIFI_GUEST_SSID,WIFI_GUEST);
		wifiBandPage.setSecurityType(WIFI_GUEST_SECURITY_TYPE,WIFI_GUEST);
		wifiBandPage.setWifiPassword(WIFI_GUEST_PASSWORD, WIFI_GUEST);
		wifiBandPage.setGuestWifiDuration(WIFI_GUEST_DURATION);
		wifiBandPage.saveWithPopup();
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(wifiBandPage.getWifiSSID(WIFI_GUEST), WIFI_GUEST_SSID, "WiFi  5GHz SSID is not the same as configured");
		softAssert.assertEquals(wifiBandPage.getWifiPassword(WIFI_GUEST), WIFI_GUEST_PASSWORD, "WiFi  guest password is not the same as configured");
		softAssert.assertEquals(wifiBandPage.getSecurityType(WIFI_GUEST), WIFI_GUEST_SECURITY_TYPE, "WiFi  guest Security type is not the same as configured");
		softAssert.assertEquals(wifiBandPage.getWifiGuestDuration(), WIFI_GUEST_DURATION, "WiFi guest duration is not the same as configured");
		softAssert.assertEquals(wifiBandPage.isGuestWifiEnabled(), true, "WiFi guest turned OFF");
		softAssert.assertAll();
	}
}