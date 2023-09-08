package base;

import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.FavoritesPage;
import pages.FirewallPage;
import pages.LoginPage;
import pages.NetworkPage;
import pages.RemoteAccessPage;
import pages.VPNPage;
import utils.ExtentManager;

public class BaseTests{

    private WebDriver driver;
    protected LoginPage loginPage;
    protected FavoritesPage favoritesPage;
    protected NetworkPage networkPage;
    protected FirewallPage firewallPage;
    protected VPNPage vpnPage;
    protected RemoteAccessPage remoteAccessPage;
    
    
    
//    
//    @BeforeTest
//    public void setUp(){
//        WebDriverManager.chromedriver().setup();		
//        ChromeOptions options = new ChromeOptions();
//        options.addArguments("--remote-allow-origins=*");
//		driver = new ChromeDriver(options);
//		driver.manage().deleteAllCookies();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//    }

    @BeforeSuite
	public void loadConfig() {
    	System.out.println("inside before suite");
    	try {
			ExtentManager.setExtent();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
    
    @BeforeClass
    public void goHome(){
    	WebDriverManager.chromedriver().setup();		
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
		driver = new ChromeDriver(options);
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		ExtentManager.setDriver(driver);
        driver.get("http://192.168.1.1/");
        loginPage = new LoginPage(driver);
        loginPage.setPassword("test1234");
        favoritesPage = loginPage.clickLoginButton();
        assertTrue(favoritesPage.isLoggedin(), "Sorry you are not logged in");
    }

//    @AfterMethod
//    public void takeScreenshot(ITestResult result) {
//    	try {
//    		Thread.sleep(3000);
//			File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//			FileUtils.copyFile(scrFile, new File("C:\\Users\\aladdine.dridi\\eclipse-workspace\\Reglisse\\src\\main\\resources\\screenshots\\"+result.getName()+".png"));
//		} catch (IOException e) {
//			e.printStackTrace();
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//    }
    
    @AfterClass
	public void tearDown() {
		System.out.println("inside after method");
		try {
			Thread.sleep(1000);
			driver.quit();
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
    
//    @AfterClass
//    public void tearDown(){
//        driver.quit();
//    }

    @AfterSuite
	public void afterSuite() {
		System.out.println("inside after suite");
		ExtentManager.endReport();
	}

  
}