package wifi;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.BaseClass;
import pages.FavoritesPage;
import pages.LoginPage;
import pages.NetworkPage;
import pages.WifiPage;

public class WifiTests {
	
	
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();		
		WebDriver driver = new ChromeDriver();
		System.out.println("before setup");
		BaseClass base = new BaseClass();
		base.setUp(driver);
		System.out.println("after setup");
		LoginPage loginPage = base.goToLoginPage();
		System.out.println("after going to login");
		loginPage.setPassword("test1234");
		System.out.println("after pass");
		FavoritesPage favoritesPage= loginPage.clickLoginButton();
		
		favoritesPage.nextSlide();
		
		NetworkPage networkPage = new NetworkPage(driver);
		WifiPage wifiPage = networkPage.clickWifiTile();
		
		
	}
   

}
