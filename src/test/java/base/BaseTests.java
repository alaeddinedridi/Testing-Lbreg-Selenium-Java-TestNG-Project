package base;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.FavoritesPage;
import pages.LoginPage;

public class BaseTests {

    private WebDriver driver;
    protected LoginPage loginPage;

    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();		
		driver = new ChromeDriver();
    }

    @BeforeMethod
    public void goHome(){
        driver.get("http://192.168.1.1/");
        loginPage = new LoginPage(driver);
    }

//    @AfterClass
//    public void tearDown(){
//        driver.quit();
//    }

   

  
}