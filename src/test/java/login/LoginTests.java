package login;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

import base.BaseTests;
import pages.FavoritesPage;
import pages.WifiBandPage;
import pages.WifiPage;



public class LoginTests extends BaseTests{
	
	@Test
    public void testSuccessfulLogin(){
        loginPage.setPassword("test1234");
        FavoritesPage favoritesPage = loginPage.clickLoginButton();
        assertTrue(favoritesPage.isLoggedin(), "Sorry you are not logged in");
        favoritesPage.nextSlide();
        WifiPage wifiPage=favoritesPage.clickOnWifiTile();
        // here we set values both or 2
        WifiBandPage wifi2GBandPage = wifiPage.configWifi2G("2");
        wifi2GBandPage.setWifiSSID("REG-ALA-2.4G");
        wifi2GBandPage.setWifiPassword("dridi@1234");
        wifi2GBandPage.setSeperateBands("0");
        wifi2GBandPage.advancedParams();
        wifi2GBandPage.setSecurityType("wpa2p");
        wifi2GBandPage.setChannel("6","2");
        wifi2GBandPage.setStandardMode("bgn","2");
        wifi2GBandPage.setWPS("pushbutton");
        wifi2GBandPage.save();
        
        WifiBandPage wifi5GBandPage = wifiPage.configWifi5G();
        wifi5GBandPage.setWifiSSID("REG-ALA-5G");
        wifi5GBandPage.setWifiPassword("dridi@12345");
        wifi5GBandPage.setSeperateBands("0");
        wifi5GBandPage.advancedParams();
        wifi5GBandPage.setSecurityType("wpa2p");
        wifi5GBandPage.setChannel("36","5");
        wifi5GBandPage.setStandardMode("ac","5");
        wifi5GBandPage.setWPS("pushbutton");
        wifi5GBandPage.save();
        
	}
}
