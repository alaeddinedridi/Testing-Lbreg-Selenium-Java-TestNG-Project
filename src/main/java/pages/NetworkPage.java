package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NetworkPage {

	private WebDriver driver;
	
	
	public NetworkPage(WebDriver driver) {
		this.driver=driver;
	}
	
	private void clickLink(String id){
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(By.id(id)));
        driver.findElement(By.id(id)).click();
    }
	
	
	public WifiPage clickWifiTile(){
        clickLink("wifiAdvanced_Fav");
        return new WifiPage(driver);
        
    }
	
	
	
}
