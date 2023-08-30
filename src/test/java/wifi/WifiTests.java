package wifi;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.util.HashMap;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import base.BaseTests;
import dataproviders.WifiDataProvider;
import pages.FavoritesPage;
import pages.WifiBandPage;
import pages.WifiPage;

public class WifiTests extends BaseTests{
	
	WifiPage wifiPage;
	WifiBandPage wifiBandPage;
	
	@Test(priority = 1,dataProvider = "wifi24G",dataProviderClass = WifiDataProvider.class)
    public void testWifi24G(HashMap<String, String> wifiData){
//		System.out.println("this is from excel file : "+wifiData.get("SSID"));
//		System.out.println("this is from excel file : "+wifiData.get("Band"));
//		System.out.println("this is from excel file : "+wifiData.get("Password"));
//		System.out.println("this is from excel file : "+ wifiData.get("SeperateBands").substring(0, wifiData.get("SeperateBands").indexOf('.')));
		System.out.println("this is from excel file 2.4G: "+wifiData.get("SecurityType"));
//		System.out.println("this is from excel file : "+wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.')));
//		System.out.println("this is from excel file : "+wifiData.get("StandardMode"));
//		System.out.println("this is from excel file : "+wifiData.get("WPS"));
        favoritesPage.nextPage();
        wifiPage=favoritesPage.clickOnWifiTile();
        wifiPage.toFrame();
        // here we set values both or 2
        wifiBandPage = wifiPage.configWifi2G("2");
        wifiBandPage.setWifiSSID(wifiData.get("SSID"),wifiData.get("Band"));
        wifiBandPage.setWifiPassword(wifiData.get("Password"),wifiData.get("Band"));
        wifiBandPage.setSeperateBands(wifiData.get("SeperateBands").substring(0, wifiData.get("SeperateBands").indexOf('.')));
        wifiBandPage.advancedParams();
        wifiBandPage.setSecurityType(wifiData.get("SecurityType"),wifiData.get("Band"));
        wifiBandPage.setChannel(wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.')),wifiData.get("Band"));
        wifiBandPage.setStandardMode(wifiData.get("StandardMode"),wifiData.get("Band"));
        wifiBandPage.setWPS(wifiData.get("WPS"));
        wifiBandPage.save();
//        wifiPage.toFrame();
        wifiPage.configWifi2G("2");
        wifiBandPage.advancedParams();
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(wifiBandPage.getWifiSSID(wifiData.get("Band")), wifiData.get("SSID"), "WiFi  2.4GHz SSID is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWifiPassword(wifiData.get("Band")), wifiData.get("Password"), "WiFi  2.4GHz password is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getSecurityType(wifiData.get("Band")), wifiData.get("SecurityType"), "WiFi  2.4GHz Security type is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWifiChannel(wifiData.get("Band")), wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.')) , "WiFi 2.4GHz channel is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getStandardMode(wifiData.get("Band")), wifiData.get("StandardMode"), "WiFi 2.4GHz standard mode is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWPS(), wifiData.get("WPS"), "WiFi 2.4GHz WPS mode is not the same as configured");
        softAssert.assertAll();
	}
   
	@Test(priority=2,dataProvider = "wifi5G",dataProviderClass = WifiDataProvider.class)
    public void testWifi5G(HashMap<String, String> wifiData){
		
//		System.out.println("this is from excel file : "+wifiData.get("SSID"));
//		System.out.println("this is from excel file : "+wifiData.get("Band"));
//		System.out.println("this is from excel file : "+wifiData.get("Password"));
//		System.out.println("this is from excel file : "+ wifiData.get("SeperateBands").substring(0, wifiData.get("SeperateBands").indexOf('.')));
//		System.out.println("this is from excel file : "+wifiData.get("SecurityType"));
//		System.out.println("this is from excel file : "+wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.')));
//		System.out.println("this is from excel file : "+wifiData.get("StandardMode"));
//		System.out.println("this is from excel file : "+wifiData.get("WPS"));
		
		System.out.println("this is from excel file 5G: "+wifiData.get("SecurityType"));
		wifiBandPage.goBack();
		wifiBandPage = wifiPage.configWifi5G();
        wifiBandPage.setWifiSSID(wifiData.get("SSID"),wifiData.get("Band"));
        wifiBandPage.setWifiPassword(wifiData.get("Password"),wifiData.get("Band"));
        wifiBandPage.setSeperateBands(wifiData.get("SeperateBands").substring(0, wifiData.get("SeperateBands").indexOf('.')));
        wifiBandPage.advancedParams();
        wifiBandPage.setSecurityType(wifiData.get("SecurityType"),wifiData.get("Band"));
        wifiBandPage.setChannel(wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.')),wifiData.get("Band"));
        wifiBandPage.setStandardMode(wifiData.get("StandardMode"),wifiData.get("Band"));
        wifiBandPage.setWPS(wifiData.get("WPS"));
        wifiBandPage.save();
        wifiPage.configWifi5G();
        wifiBandPage.advancedParams();
        SoftAssert softAssert = new SoftAssert();
        softAssert.assertEquals(wifiBandPage.getWifiSSID(wifiData.get("Band")), wifiData.get("SSID"), "WiFi  5GHz SSID is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWifiPassword(wifiData.get("Band")), wifiData.get("Password"), "WiFi  5GHz password is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getSecurityType(wifiData.get("Band")), wifiData.get("SecurityType"), "WiFi  5GHz Security type is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWifiChannel(wifiData.get("Band")), wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.')), "WiFi 5GHz channel is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getStandardMode(wifiData.get("Band")), wifiData.get("StandardMode"), "WiFi 5GHz standard mode is not the same as configured");
        softAssert.assertEquals(wifiBandPage.getWPS(), wifiData.get("WPS"), "WiFi 5GHz WPS mode is not the same as configured");
        softAssert.assertAll();
	}
   
	@Test(priority=3,dataProvider = "wifiGuest",dataProviderClass = WifiDataProvider.class)
	public void testWifiGuest(HashMap<String, String> wifiData) {
		
//		System.out.println("this is from excel file : "+wifiData.get("SSID"));
//		System.out.println("this is from excel file : "+wifiData.get("Band"));
//		System.out.println("this is from excel file : "+wifiData.get("Password"));
		System.out.println("this is from excel file guest: "+wifiData.get("SecurityType"));
//		System.out.println("this is from excel file : "+wifiData.get("WPS"));
		
		
		wifiBandPage.goBack();
		wifiBandPage = wifiPage.configWifiGuest();
		wifiBandPage.enableGuestWifi();
		wifiBandPage.setWifiSSID(wifiData.get("SSID"),wifiData.get("Band"));
		wifiBandPage.setSecurityType(wifiData.get("SecurityType"),wifiData.get("Band"));
		wifiBandPage.setWifiPassword(wifiData.get("Password"), wifiData.get("Band"));
		wifiBandPage.setGuestWifiDuration(wifiData.get("Duration").substring(0, wifiData.get("Duration").indexOf('.')));
		wifiBandPage.saveWithPopup();
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(wifiBandPage.getWifiSSID(wifiData.get("Band")), wifiData.get("SSID"), "WiFi  5GHz SSID is not the same as configured");
		softAssert.assertEquals(wifiBandPage.getWifiPassword(wifiData.get("Band")), wifiData.get("Password"), "WiFi  guest password is not the same as configured");
		softAssert.assertEquals(wifiBandPage.getSecurityType(wifiData.get("Band")), wifiData.get("SecurityType"), "WiFi  guest Security type is not the same as configured");
		softAssert.assertEquals(wifiBandPage.getWifiGuestDuration(), wifiData.get("Duration").substring(0, wifiData.get("Duration").indexOf('.')), "WiFi guest duration is not the same as configured");
		softAssert.assertEquals(wifiBandPage.isGuestWifiEnabled(), true, "WiFi guest turned OFF");
		softAssert.assertAll();
	}
}