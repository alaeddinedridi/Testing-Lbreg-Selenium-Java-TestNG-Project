package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import base.BaseClass;

public class FavoritesPage extends BaseClass{

	private WebDriver driver;
	private By right_arrow = By.xpath("//div[contains(@class, 'navarrow right')]");
	private By favoritesTile = By.id("favorites");
	private By wifiTile = By.id("wifiAdvancedTitle");
	
	public FavoritesPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public void nextSlide() {
		 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		 wait.until(ExpectedConditions.elementToBeClickable(right_arrow)).click(); 
	}
	
	public WifiPage clickOnWifiTile() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(wifiTile)).click();
		return new WifiPage(driver);
	}
	
	public boolean isLoggedin() {
		try {
			 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
			 wait.until(ExpectedConditions.presenceOfElementLocated(favoritesTile));
			 return true;
		}catch(Exception e) {
			return false;
		}
			
	}
}
