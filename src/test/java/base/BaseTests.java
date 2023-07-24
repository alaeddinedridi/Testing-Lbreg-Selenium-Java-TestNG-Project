package base;

import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.FavoritesPage;
import pages.FirewallPage;
import pages.LoginPage;
import pages.NetworkPage;
import pages.RemoteAccessPage;
import pages.VPNPage;

public class BaseTests {

    private WebDriver driver;
    protected LoginPage loginPage;
    protected FavoritesPage favoritesPage;
    protected NetworkPage networkPage;
    protected FirewallPage firewallPage;
    protected VPNPage vpnPage;
    protected RemoteAccessPage remoteAccessPage;
    
    
    /* 
     * ************************************   WIFI   ************************************
     * */
    
    // Wifi 2.4G test variables
    protected final String WIFI_BAND_24G="2G";
    protected final String WIFI_24G_SSID="Safran-ALA-2.4G";
    protected final String WIFI_24G_PASSWORD="dridi@1234";
    protected final String WIFI_24G_CHANNEL="6";
    protected final String WIFI_24G_SECURITY_TYPE="wpa2p";
    protected final String WIFI_24G_STANDARD_MODE="bgn";
    protected final String WIFI_24G_SEPERATE_BANDS="0";
    protected final String WIFI_24G_WPS="pushbutton";
    
    
    // Wifi 5G test variables
    protected final String WIFI_BAND_5G="5G";
    protected final String WIFI_5G_SSID="Safran-ALA-5G";
    protected final String WIFI_5G_PASSWORD="dridi@12345";
    protected final String WIFI_5G_CHANNEL="36";
    protected final String WIFI_5G_SECURITY_TYPE="wpa2p";
    protected final String WIFI_5G_STANDARD_MODE="ac";
    protected final String WIFI_5G_SEPERATE_BANDS="0";
    protected final String WIFI_5G_WPS="pushbutton";
    
    
    // Wifi guest test variables
    protected final String WIFI_GUEST="guest";
    protected final String WIFI_GUEST_SSID="Safran-ALA-Guest";
    protected final String WIFI_GUEST_PASSWORD="dridi@guest";
    protected final String WIFI_GUEST_CHANNEL="36";
    protected final String WIFI_GUEST_SECURITY_TYPE="wpa2p";
    protected final String WIFI_GUEST_DURATION="0";
    
    
    /* 
     * ************************************   VPN   ************************************
     * */
    
    
    
    // Nomade VPN
    protected final String VPN_USERNAME="ALAVPN";
    protected final String VPN_PASSWORD="Test@1234";
    
    // Site to site VPN
    
    protected final String VPN_SITE_NAME="ALAVPN";
    protected final String VPN_REMOTE_SITE_PUBLIC_ADDR="172.16.33.151";
    protected final String VPN_REMOTE_SITE_NETWORK_ADDR="192.168.3.0/24";
    protected final String VPN_SITE_REMOTE_EQUIPMENT="s2s-dfault";
    
    
    
    @BeforeTest
    public void setUp(){
        WebDriverManager.chromedriver().setup();		
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(options);
		
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @BeforeClass
    public void goHome(){
        driver.get("http://192.168.1.1/");
        loginPage = new LoginPage(driver);
        loginPage.setPassword("test1234");
        favoritesPage = loginPage.clickLoginButton();
        assertTrue(favoritesPage.isLoggedin(), "Sorry you are not logged in");
    }

    @AfterMethod
    public void takeScreenshot(ITestResult result) {
    	try {
    		Thread.sleep(3000);
			File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(scrFile, new File("C:\\Users\\aladdine.dridi\\eclipse-workspace\\Reglisse\\src\\main\\resources\\screenshots\\"+result.getName()+".png"));
		} catch (IOException e) {
			e.printStackTrace();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
//    @AfterClass
//    public void tearDown(){
//        driver.quit();
//    }

   

  
}