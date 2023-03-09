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
        WifiBandPage wifiBandPage = wifiPage.configWifi();
        wifiBandPage.setWifiSSID("REG-ALA-2.4G");
        wifiBandPage.setWifiPassword("dridi@1234");
        wifiBandPage.setSeperateBands("0");
        wifiBandPage.advancedParams();
        wifiBandPage.setSecurityType("wpa2p");
        wifiBandPage.setChannel("6");
        wifiBandPage.setStandardMode("bgn");
        wifiBandPage.setWPS("pushbutton");
        wifiBandPage.save();
	}
}
