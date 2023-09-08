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
//		System.out.println("this is from excel file 2.4G: "+wifiData.get("SecurityType"));
//		System.out.println("this is from excel file : "+wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.')));
//		System.out.println("this is from excel file : "+wifiData.get("StandardMode"));
//		System.out.println("this is from excel file : "+wifiData.get("WPS"));
		
		String ssid=wifiData.get("SSID");
//        String password=wifiData.get("Password");
//        String seperateBands=wifiData.get("SeperateBands").substring(0, wifiData.get("SeperateBands").indexOf('.'));
        String band=wifiData.get("Band");
//        String securityType=wifiData.get("SecurityType");
//        String channel=wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.'));
//        String standardMode=wifiData.get("StandardMode");
//        String wps=wifiData.get("WPS");
        
		
		favoritesPage.nextPage();
        wifiPage=favoritesPage.clickOnWifiTile();
        wifiPage.toFrame();
        
        
        
        // here we set values both or 2
        wifiBandPage = wifiPage.configWifi2G("2");
        System.out.println("this is the band : "+band);
        System.out.println("this is the ssid : "+ssid);
//        System.out.println("this is wifi ssid:" + wifiBandPage.getWifiSSID(band));
        wifiBandPage.setWifiSSID("SAFSAF",band);
//        wifiBandPage.setWifiPassword(password,band);
//        wifiBandPage.setSeperateBands(seperateBands);
//        wifiBandPage.advancedParams();
//        wifiBandPage.setSecurityType(securityType,band);
//        wifiBandPage.setChannel(channel,band);
//        wifiBandPage.setStandardMode(standardMode,band);
//        wifiBandPage.setWPS(wps);
//        wifiBandPage.save();
//	        wifiPage.toFrame();
//        wifiPage.configWifi2G("2");
//        wifiBandPage.advancedParams();
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(wifiBandPage.getWifiSSID(band), ssid, "WiFi  2.4GHz SSID is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWifiPassword(band), password, "WiFi  2.4GHz password is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getSecurityType(band), securityType, "WiFi  2.4GHz Security type is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWifiChannel(band), channel , "WiFi 2.4GHz channel is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getStandardMode(band), standardMode, "WiFi 2.4GHz standard mode is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWPS(), wps, "WiFi 2.4GHz WPS mode is not the same as configured");
//        softAssert.assertAll();
	
		
        
	}
   
	
//	@Test(priority=2,dataProvider = "wifi5G",dataProviderClass = WifiDataProvider.class)
//    public void testWifi5G(HashMap<String, String> wifiData){
//		
////		System.out.println("this is from excel file : "+wifiData.get("SSID"));
////		System.out.println("this is from excel file : "+wifiData.get("Band"));
////		System.out.println("this is from excel file : "+wifiData.get("Password"));
////		System.out.println("this is from excel file : "+ wifiData.get("SeperateBands").substring(0, wifiData.get("SeperateBands").indexOf('.')));
////		System.out.println("this is from excel file : "+wifiData.get("SecurityType"));
////		System.out.println("this is from excel file : "+wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.')));
////		System.out.println("this is from excel file : "+wifiData.get("StandardMode"));
////		System.out.println("this is from excel file : "+wifiData.get("WPS"));
//		
////		System.out.println("this is from excel file 5G: "+wifiData.get("SecurityType"));
//		
//		String SSID=wifiData.get("SSID");
//        String password=wifiData.get("Password");
//        String seperateBands=wifiData.get("SeperateBands").substring(0, wifiData.get("SeperateBands").indexOf('.'));
//        String band=wifiData.get("Band");
//        String securityType=wifiData.get("SecurityType");
//        String channel=wifiData.get("Channel").substring(0, wifiData.get("Channel").indexOf('.'));
//        String standardMode=wifiData.get("StandardMode");
//        String wps=wifiData.get("WPS");
//        
//        wifiBandPage.setWifiSSID(SSID,band);
//        wifiBandPage.setWifiPassword(password,band);
//        wifiBandPage.setSeperateBands(seperateBands);
//        wifiBandPage.advancedParams();
//        wifiBandPage.setSecurityType(securityType,band);
//        wifiBandPage.setChannel(channel,band);
//        wifiBandPage.setStandardMode(standardMode,band);
//        wifiBandPage.setWPS(wps);
//        wifiBandPage.save();
//        wifiPage.configWifi5G();
//        wifiBandPage.advancedParams();
//        SoftAssert softAssert = new SoftAssert();
//        softAssert.assertEquals(wifiBandPage.getWifiSSID(band), SSID, "WiFi  5GHz SSID is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWifiPassword(band), password, "WiFi  5GHz password is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getSecurityType(band), securityType, "WiFi  5GHz Security type is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWifiChannel(band), channel, "WiFi 5GHz channel is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getStandardMode(band), standardMode, "WiFi 5GHz standard mode is not the same as configured");
//        softAssert.assertEquals(wifiBandPage.getWPS(), wps, "WiFi 5GHz WPS mode is not the same as configured");
//        softAssert.assertAll();
//	}
//   
//	@Test(priority=3,dataProvider = "wifiGuest",dataProviderClass = WifiDataProvider.class)
//	public void testWifiGuest(HashMap<String, String> wifiData) {
//		
////		System.out.println("this is from excel file : "+wifiData.get("SSID"));
////		System.out.println("this is from excel file : "+wifiData.get("Band"));
////		System.out.println("this is from excel file : "+wifiData.get("Password"));
////		System.out.println("this is from excel file guest: "+wifiData.get("SecurityType"));
////		System.out.println("this is from excel file : "+wifiData.get("WPS"));
//		
//		
//		String SSID=wifiData.get("SSID");
//		String password=wifiData.get("Password");
//		String band=wifiData.get("Band");
//		String securityType=wifiData.get("SecurityType");
//		String duration=wifiData.get("Duration").substring(0, wifiData.get("Duration").indexOf('.'));
//		
//		
//		wifiBandPage.goBack();
//		wifiBandPage = wifiPage.configWifiGuest();
//		wifiBandPage.enableGuestWifi();
//		wifiBandPage.setWifiSSID(SSID,band);
//		wifiBandPage.setSecurityType(wifiData.get("SecurityType"),band);
//		wifiBandPage.setWifiPassword(password, band);
//		wifiBandPage.setGuestWifiDuration(wifiData.get("Duration").substring(0, wifiData.get("Duration").indexOf('.')));
//		wifiBandPage.saveWithPopup();
//		
//		SoftAssert softAssert = new SoftAssert();
//		softAssert.assertEquals(wifiBandPage.getWifiSSID(band), SSID, "WiFi  5GHz SSID is not the same as configured");
//		softAssert.assertEquals(wifiBandPage.getWifiPassword(band), password, "WiFi  guest password is not the same as configured");
//		softAssert.assertEquals(wifiBandPage.getSecurityType(band), securityType, "WiFi  guest Security type is not the same as configured");
//		softAssert.assertEquals(wifiBandPage.getWifiGuestDuration(), duration, "WiFi guest duration is not the same as configured");
//		softAssert.assertEquals(wifiBandPage.isGuestWifiEnabled(), true, "WiFi guest turned OFF");
//		softAssert.assertAll();
//	}
}