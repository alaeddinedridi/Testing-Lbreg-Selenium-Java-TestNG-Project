package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {

	private WebDriver driver;
	
	@Before
	 public void setUp(){
        WebDriverManager.chromedriver().setup();		
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
		driver = new ChromeDriver(options);
		
		//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
	
	
	
}
