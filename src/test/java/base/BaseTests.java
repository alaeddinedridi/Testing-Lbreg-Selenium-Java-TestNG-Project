package base;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.FavoritesPage;
import pages.FirewallPage;
import pages.LoginPage;
import pages.NetworkPage;

public class BaseTests {

    private WebDriver driver;
    protected LoginPage loginPage;
    protected FavoritesPage favoritesPage;
    protected NetworkPage networkPage;
    protected FirewallPage firewallPage;
    
    
    
    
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

//    @AfterClass
//    public void tearDown(){
//        driver.quit();
//    }

   

  
}